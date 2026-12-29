
package com.fruitmonster.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends Activity {

    private Spinner gameSpinner;
    private TextView status;
    private List<ResolveInfo> games;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 45, 28, 30);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.rgb(16, 16, 32));

        TextView title = new TextView(this);
        title.setText("🍉 FRUIT MONSTER AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("AUTO GAME PLAYER");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setPadding(0, 10, 0, 30);
        root.addView(subtitle);

        TextView label = new TextView(this);
        label.setText("PILIH GAME:");
        label.setTextColor(Color.WHITE);
        label.setTextSize(16);
        root.addView(label);

        gameSpinner = new Spinner(this);
        root.addView(gameSpinner);

        Button refresh = new Button(this);
        refresh.setText("MUAT ULANG DAFTAR GAME");
        root.addView(refresh);

        Button launch = new Button(this);
        launch.setText("JALANKAN GAME");
        root.addView(launch);

        status = new TextView(this);
        status.setTextColor(Color.YELLOW);
        status.setTextSize(15);
        status.setPadding(0, 25, 0, 0);
        status.setText("STATUS: SIAP MEMILIH GAME");
        root.addView(status);

        setContentView(root);

        refresh.setOnClickListener(v -> loadGames());
        launch.setOnClickListener(v -> launchGame());

        loadGames();
    }

    private void loadGames() {
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        games = getPackageManager().queryIntentActivities(
            intent, PackageManager.MATCH_ALL
        );

        games.removeIf(info ->
            info.activityInfo.packageName.equals(getPackageName())
        );

        Collections.sort(games, Comparator.comparing(
            info -> info.loadLabel(getPackageManager()).toString()
                .toLowerCase()
        ));

        List<String> names = new ArrayList<>();

        for (ResolveInfo info : games) {
            names.add(info.loadLabel(getPackageManager()).toString());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_item,
            names
        );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        gameSpinner.setAdapter(adapter);

        status.setText(
            games.isEmpty()
                ? "STATUS: TIDAK ADA APLIKASI DITEMUKAN"
                : "STATUS: " + games.size() + " APLIKASI DITEMUKAN"
        );
    }

    private void launchGame() {
        int position = gameSpinner.getSelectedItemPosition();

        if (games == null || position < 0 || position >= games.size()) {
            status.setText("STATUS: PILIH APLIKASI DULU");
            return;
        }

        String packageName =
            games.get(position).activityInfo.packageName;

        Intent launchIntent =
            getPackageManager().getLaunchIntentForPackage(packageName);

        if (launchIntent != null) {
            startActivity(launchIntent);
            status.setText("STATUS: GAME DIBUKA");
        } else {
            status.setText("STATUS: GAME TIDAK BISA DIBUKA");
        }
    }
}
