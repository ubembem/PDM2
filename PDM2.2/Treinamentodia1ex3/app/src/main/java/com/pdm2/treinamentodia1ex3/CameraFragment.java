package com.pdm2.treinamentodia1ex3;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.pdm2.treinamentodia1ex3.databinding.FragmentCameraBinding;


public class CameraFragment extends Fragment {
    private FragmentCameraBinding binding;
    private ActivityResultLauncher<Intent> cameraLauncher;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        cameraLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            Bitmap foto = null;
                            foto = result.getData().getParcelableExtra("data", Bitmap.class);
                            if (foto != null) {
                                binding.imageViewFoto.setImageBitmap(foto);
                            }
                        }
                    }
                });
    }
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentCameraBinding.inflate(inflater, container, false);
        setHasOptionsMenu(true);
        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                if(cameraLauncher != null){
                    cameraLauncher.launch(intent);
                }else{
                    Toast.makeText(requireContext(), "CameraLauncher não inicializada!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return binding.getRoot();

    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        inflater.inflate(R.menu.menu_camera, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_pegar_foto) {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (cameraLauncher != null) {
                cameraLauncher.launch(intent);
                return true;
            }
            if (id == R.id.action_mudar_camera) {
                Toast.makeText(requireContext(), "Câmera alterada", Toast.LENGTH_SHORT).show();
                return true;
            }
            if (id == R.id.action_salvar) {
                if (binding.imageViewFoto.getDrawable() != null) {
                    Toast.makeText(requireContext(), "Foto salva na galeria!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(requireContext(), "Tire uma foto primeiro!", Toast.LENGTH_SHORT).show();
                }
                return true;
            }
        }
        return super.onOptionsItemSelected(item);
    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}