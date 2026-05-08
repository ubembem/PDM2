package com.pdm2.prova2treino1.ui.personagem;

import androidx.recyclerview.widget.RecyclerView;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;

public class SpaceItemDecoration extends RecyclerView.ItemDecoration {

    private final int space;

    public SpaceItemDecoration(int space) {
        this.space = space;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view,
                               @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {

        outRect.left = space;
        outRect.right = space;
        outRect.bottom = space;


        if (parent.getChildAdapterPosition(view) < 2) {
            outRect.top = space;
        }
    }
}
