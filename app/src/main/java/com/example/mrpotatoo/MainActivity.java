package com.example.mrpotatoo;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity merupakan layar utama aplikasi MrPotato yang berfungsi
 * mengatur visibilitas bagian tubuh karakter melalui interaksi CheckBox
 * serta mencatat perubahan status dan siklus hidup Activity ke Logcat.
 *
 * @author Muhammad Atolano (22415031)
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG_LIFECYCLE = "MrPotato_Lifecycle";
    private static final String TAG_CHECKBOX = "MrPotato_CheckBox";

    private ImageView imgHat, imgEyebrows, imgEyes, imgGlasses, imgNose;
    private ImageView imgEars, imgMustache, imgMouth, imgArms, imgShoes;

    private CheckBox cbHat, cbEyebrows, cbEyes, cbGlasses, cbNose;
    private CheckBox cbEars, cbMustache, cbMouth, cbArms, cbShoes;

    private Button btnShowAll, btnHideAll;
    private boolean isBulkAction = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG_LIFECYCLE, "onCreate: Activity dibuat dan layout dimuat");

        initViews();
        setupAllListeners();
    }

    private void initViews() {
        imgHat = findViewById(R.id.imgHat);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgEyes = findViewById(R.id.imgEyes);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgNose = findViewById(R.id.imgNose);
        imgEars = findViewById(R.id.imgEars);
        imgMustache = findViewById(R.id.imgMustache);
        imgMouth = findViewById(R.id.imgMouth);
        imgArms = findViewById(R.id.imgArms);
        imgShoes = findViewById(R.id.imgShoes);

        cbHat = findViewById(R.id.cbHat);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbEyes = findViewById(R.id.cbEyes);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbNose = findViewById(R.id.cbNose);
        cbEars = findViewById(R.id.cbEars);
        cbMustache = findViewById(R.id.cbMustache);
        cbMouth = findViewById(R.id.cbMouth);
        cbArms = findViewById(R.id.cbArms);
        cbShoes = findViewById(R.id.cbShoes);

        btnShowAll = findViewById(R.id.btnShowAll);
        btnHideAll = findViewById(R.id.btnHideAll);
    }

    private void setupAllListeners() {
        bindCheckBoxWithImage(cbHat, imgHat, "Topi");
        bindCheckBoxWithImage(cbEyebrows, imgEyebrows, "Alis");
        bindCheckBoxWithImage(cbEyes, imgEyes, "Mata");
        bindCheckBoxWithImage(cbGlasses, imgGlasses, "Kacamata");
        bindCheckBoxWithImage(cbNose, imgNose, "Hidung");
        bindCheckBoxWithImage(cbEars, imgEars, "Telinga");
        bindCheckBoxWithImage(cbMustache, imgMustache, "Kumis");
        bindCheckBoxWithImage(cbMouth, imgMouth, "Mulut");
        bindCheckBoxWithImage(cbArms, imgArms, "Tangan");
        bindCheckBoxWithImage(cbShoes, imgShoes, "Sepatu");

        btnShowAll.setOnClickListener(v -> toggleAllParts(true));
        btnHideAll.setOnClickListener(v -> toggleAllParts(false));
    }

    private void bindCheckBoxWithImage(CheckBox checkBox, final ImageView targetImage, final String partName) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                targetImage.setVisibility(View.VISIBLE);
                Log.d(TAG_CHECKBOX, partName + " -> VISIBLE");
                if (!isBulkAction) {
                    Toast.makeText(this, getString(R.string.toast_tampil, partName), Toast.LENGTH_SHORT).show();
                }
            } else {
                targetImage.setVisibility(View.INVISIBLE);
                Log.d(TAG_CHECKBOX, partName + " -> INVISIBLE");
                if (!isBulkAction) {
                    Toast.makeText(this, getString(R.string.toast_sembunyi, partName), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void toggleAllParts(boolean showAll) {
        isBulkAction = true;
        CheckBox[] allCheckBoxes = {
                cbHat, cbEyebrows, cbEyes, cbGlasses, cbNose,
                cbEars, cbMustache, cbMouth, cbArms, cbShoes
        };

        for (CheckBox cb : allCheckBoxes) {
            cb.setChecked(showAll);
        }
        isBulkAction = false;

        String statusMsg = showAll ? "Semua bagian tubuh ditampilkan" : "Semua bagian tubuh disembunyikan";
        Toast.makeText(this, statusMsg, Toast.LENGTH_SHORT).show();
        Log.d(TAG_CHECKBOX, "Bulk action: " + statusMsg);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG_LIFECYCLE, "onStart: Activity mulai terlihat di layar");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG_LIFECYCLE, "onResume: Activity siap berinteraksi dengan pengguna");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG_LIFECYCLE, "onPause: Activity kehilangan fokus sementara");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG_LIFECYCLE, "onStop: Activity tidak lagi terlihat di layar");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG_LIFECYCLE, "onDestroy: Activity dihancurkan dari memori");
    }
}