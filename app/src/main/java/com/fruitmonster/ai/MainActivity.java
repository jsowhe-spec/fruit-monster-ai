
package com.fruitmonster.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    private TextView status;
    private static final int REQUEST_SCREEN_CAPTURE = 1001;
    private MediaProjectionManager projectionManager;
    private boolean permissionGranted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        projectionManager = (MediaProjectionManager)
            getSystemService(Context.MEDIA_PROJECTION_SERVICE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(28, 50, 28, 30);
        root.setBackgroundColor(Color.rgb(16, 16, 32));

        TextView title = new TextView(this);
        title.setText("🍉 FRUIT MONSTER AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView version = new TextView(this);
        version.setText("VERSION 1.0");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(13);
        root.addView(version);

        status = new TextView(this);
        status.setText("STATUS: AI BELUM AKTIF");
        status.setTextColor(Color.YELLOW);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        status.setPadding(10, 30, 10, 30);
        root.addView(status);

        Button start = new Button(this);
        start.setText("MULAI PEMANTAUAN AI");
        root.addView(start);

        Button stop = new Button(this);
        stop.setText("HENTIKAN AI");
        root.addView(stop);

        TextView info = new TextView(this);
        info.setText(
            "\nFITUR\n\n" +
            "• Permintaan izin pemantauan layar\n" +
            "• Persiapan analisis tampilan game\n" +
            "• Persiapan deteksi kondisi permainan\n" +
            "• Jeda ketika iklan muncul\n\n" +
            "Interaksi iklan dan klaim hadiah dilakukan manual."
        );
        info.setTextColor(Color.WHITE);
        info.setTextSize(14);
        root.addView(info);

        start.setOnClickListener(v -> {
            if (projectionManager != null) {
                status.setText("STATUS: MEMINTA IZIN LAYAR...");
                Intent captureIntent =
                    projectionManager.createScreenCaptureIntent();
                startActivityForResult(
                    captureIntent, REQUEST_SCREEN_CAPTURE
                );
            } else {
                status.setText("STATUS: FITUR LAYAR TIDAK TERSEDIA");
            }
        });

        stop.setOnClickListener(v -> {
            permissionGranted = false;
            status.setText("STATUS: DIHENTIKAN");
            status.setTextColor(Color.RED);
        });

        setContentView(root);
    }

    @Override
    protected void onActivityResult(
        int requestCode, int resultCode, Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_SCREEN_CAPTURE) {
            if (resultCode == RESULT_OK && data != null) {
                permissionGranted = true;
                status.setText("STATUS: IZIN LAYAR DIBERIKAN");
                status.setTextColor(Color.GREEN);
            } else {
                permissionGranted = false;
                status.setText("STATUS: IZIN LAYAR DITOLAK");
                status.setTextColor(Color.RED);
            }
        }
    }
}

