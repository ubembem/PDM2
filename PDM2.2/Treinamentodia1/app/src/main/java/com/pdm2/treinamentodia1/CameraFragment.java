package com.pdm2.treinamentodia1;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.pdm2.treinamentodia1.databinding.FragmentCameraBinding;

public class CameraFragment extends Fragment {
        private FragmentCameraBinding binding;
        private final ActivityResultLauncher<Intent> cameraLauncher =
                registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                        new ActivityResultCallback<ActivityResult>() {
                            @Override
                            public void onActivityResult(ActivityResult result) {
                                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                                    Intent data = result.getData();
                                    Bitmap foto = null;
                                    foto = data.getParcelableExtra("data", Bitmap.class);
                                    if (foto != null) {
                                        binding.imageViewFoto.setImageBitmap(foto);
                                    }
                                }
                            }
                        });
        @Override
        public View onCreateView(
                @NonNull LayoutInflater inflater, ViewGroup container,
                Bundle savedInstanceState
        ) {

            binding = FragmentCameraBinding.inflate(inflater, container, false);
            return binding.getRoot();

        }

        public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
            super.onViewCreated(view, savedInstanceState);

            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(intent);
        }

        @Override
        public void onDestroyView() {
            super.onDestroyView();
            binding = null;
        }

    }