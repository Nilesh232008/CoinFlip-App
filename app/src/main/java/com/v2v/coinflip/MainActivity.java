package com.v2v.coinflip;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView coinImage;
    Button flipButton;
    Random random;
    Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        coinImage = findViewById(R.id.coinImage);
        flipButton = findViewById(R.id.flipButton);
        random = new Random();
        handler = new Handler();

        flipButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                flipButton.setEnabled(false);
                animateCoinFlip();
            }
        });
    }

    private void animateCoinFlip() {
        RotateAnimation rotate = new RotateAnimation(0, 360 * 6, // 6 full rotations
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotate.setDuration(3000); // 3 seconds
        rotate.setFillAfter(true);
        coinImage.startAnimation(rotate);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                int result = random.nextInt(2); // 0 or 1
                if (result == 0) {
                    coinImage.setImageResource(R.drawable.head);
                } else {
                    coinImage.setImageResource(R.drawable.tails);
                }
                flipButton.setEnabled(true);
            }
        }, 3000);
    }
}
