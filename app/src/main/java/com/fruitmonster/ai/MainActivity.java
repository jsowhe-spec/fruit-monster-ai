package com.fruitmonster.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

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
        version.setGravity(Gravity.CENTER);
        root.addView(version);

        status = new TextView(this);
        status.setText("\nSTATUS: AI BELUM AKTIF");
        status.setTextColor(Color.YELLOW);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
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
            "• Pemantauan layar game\n" +
            "• Analisis tampilan permainan\n" +
            "• Deteksi kondisi permainan\n" +
            "• Jeda saat iklan muncul\n\n" +
            "Iklan dan klaim hadiah tetap memerlukan tindakan manual."
        );
        info.setTextColor(Color.WHITE);
        info.setTextSize(14);
        root.addView(info);

        start.setOnClickListener(v ->
            status.setText("STATUS: MENUNGGU IZIN LAYAR")
        );

        stop.setOnClickListener(v ->
            status.setText("STATUS: AI DIHENTIKAN")
        );

        setContentView(root);
    }
}
