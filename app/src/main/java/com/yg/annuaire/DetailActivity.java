package com.yg.annuaire;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/**
 * النشاط الثاني: بطاقة التدخل (ملف الخبير الكامل)
 */
public class DetailActivity extends AppCompatActivity {

    private String nom, specialite, telephone, email;
    private double latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. استرجاع البيانات المرسلة من MainActivity
        Intent in = getIntent();
        nom = in.getStringExtra("YG_EXPERT_NOM");
        specialite = in.getStringExtra("YG_EXPERT_SPECIALITE");
        telephone = in.getStringExtra("YG_EXPERT_TELEPHONE");
        email = in.getStringExtra("YG_EXPERT_EMAIL");
        double tarif = in.getDoubleExtra("YG_EXPERT_TARIF", 0);
        latitude = in.getDoubleExtra("YG_EXPERT_LATITUDE", 0);
        longitude = in.getDoubleExtra("YG_EXPERT_LONGITUDE", 0);
        boolean disponible = in.getBooleanExtra("YG_EXPERT_DISPONIBLE", false);
        int icone = in.getIntExtra("YG_EXPERT_ICONE", R.drawable.ic_build);
        int position = in.getIntExtra("YG_EXPERT_POSITION", 0);
        int total = in.getIntExtra("YG_EXPERT_TOTAL", 0);

        // 2. عرض البيانات (الترتيب = position + 1 لأن الفهرس يبدأ من 0)
        ((ImageView) findViewById(R.id.ivIconeDetail)).setImageResource(icone);
        ((TextView) findViewById(R.id.tvRang)).setText(
                String.format(Locale.FRANCE, "Intervenant n°%d sur %d", position + 1, total));
        ((TextView) findViewById(R.id.tvNomDetail)).setText(nom);
        ((TextView) findViewById(R.id.tvSpecialiteDetail)).setText(specialite);
        ((TextView) findViewById(R.id.tvTarifDetail)).setText(
                String.format(Locale.FRANCE, "Tarif : %.0f DT/h", tarif));
        ((TextView) findViewById(R.id.tvTelDetail)).setText("Téléphone : " + telephone);
        ((TextView) findViewById(R.id.tvEmailDetail)).setText("Email : " + email);
        ((TextView) findViewById(R.id.tvPositionDetail)).setText(
                String.format(Locale.US, "GPS : %.4f, %.4f", latitude, longitude));
        TextView tvDispo = findViewById(R.id.tvDispoDetail);
        tvDispo.setText(disponible ? "Disponible" : "Indisponible");
        tvDispo.setTextColor(disponible ? 0xFF2E7D32 : 0xFFC62828);

        // 3. الأزرار الثلاثة (Intents ضمنية)
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // 3.1 الاتصال: فتح لوحة الأرقام مع الرقم
        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
            lancer(intent, "Aucune application d'appel disponible.");
        });

        // 3.2 تحديد الموقع: فتح تطبيق الخرائط على إحداثيات الخبير
        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent intent = new Intent(Intent.ACTION_VIEW, geo);
            lancer(intent, "Aucune application de cartographie disponible.");
        });

        // 3.3 طلب عرض سعر: رسالة جاهزة تنتهي بالاسم الكامل (التوقيع)
        btnDevis.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            intent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                    + "Je souhaiterais obtenir un devis pour une intervention en "
                    + specialite + ".\n"
                    + "Merci de me contacter dès que possible.\n\n"
                    + "Cordialement,\n"
                    + "Youssef Gouiaa");
            lancer(intent, "Aucune application de messagerie disponible.");
        });
    }

    /** 4. التحقق من وجود تطبيق مناسب قبل startActivity وإلا إظهار Toast */
    private void lancer(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
