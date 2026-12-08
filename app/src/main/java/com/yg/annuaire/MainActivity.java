package com.yg.annuaire;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * النشاط الأول: الدليل (قائمة الخبراء)
 */
public class MainActivity extends AppCompatActivity {

    // 1. القائمة الكاملة (تبقى دائما كما هي) والمحوّل (يُنشأ مرة واحدة فقط)
    private final ArrayList<Expert> tousLesExperts = new ArrayList<>();
    private ExpertAdapter adapter;
    private ListView lvExperts;
    private CheckBox cbDisponibles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvExperts = findViewById(R.id.lvExperts);
        cbDisponibles = findViewById(R.id.cbDisponibles);

        // 2. تحميل 13 خبيرا في الذاكرة عند التشغيل
        chargerExperts();

        // 3. إنشاء المحوّل مرة واحدة فقط
        adapter = new ExpertAdapter(this, new ArrayList<>(tousLesExperts));
        lvExperts.setAdapter(adapter);

        // 4. الفلتر الديناميكي: تحديث المحوّل الموجود دون إنشاء نسخة جديدة
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrer(isChecked));

        // 5. النقر على سطر: فتح DetailActivity عبر Intent صريح
        lvExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position);
            if (e == null) return;

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("YG_EXPERT_NOM", e.getNom());
            intent.putExtra("YG_EXPERT_SPECIALITE", e.getSpecialite());
            intent.putExtra("YG_EXPERT_TARIF", e.getTarifHoraire());
            intent.putExtra("YG_EXPERT_TELEPHONE", e.getTelephone());
            intent.putExtra("YG_EXPERT_EMAIL", e.getEmail());
            intent.putExtra("YG_EXPERT_LATITUDE", e.getLatitude());
            intent.putExtra("YG_EXPERT_LONGITUDE", e.getLongitude());
            intent.putExtra("YG_EXPERT_DISPONIBLE", e.isEstDisponible());
            intent.putExtra("YG_EXPERT_ICONE", e.getIconeResId());
            // الترتيب في القائمة المعروضة (يبدأ من 0) وعدد العناصر المعروضة
            intent.putExtra("YG_EXPERT_POSITION", position);
            intent.putExtra("YG_EXPERT_TOTAL", adapter.getCount());
            startActivity(intent);
        });
    }

    /** 6. تصفية القائمة على المحوّل الحالي: clear + addAll + notifyDataSetChanged */
    private void filtrer(boolean seulementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : tousLesExperts) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                resultat.add(e);
            }
        }
        adapter.clear();
        adapter.addAll(resultat);
        adapter.notifyDataSetChanged();
    }

    /** 7. بيانات الخبراء (13 خبيرا: متاحون وغير متاحين) */
    private void chargerExperts() {
        tousLesExperts.add(new Expert("Ali Ben Salah", "Réparateur machine à café", 45,
                "+21620111001", "ali.bensalah@urgence.tn", 36.8065, 10.1815, true, R.drawable.ic_coffee));
        tousLesExperts.add(new Expert("Mohamed Trabelsi", "Serrurier", 60,
                "+21621222002", "m.trabelsi@urgence.tn", 36.8190, 10.1658, false, R.drawable.ic_lock));
        tousLesExperts.add(new Expert("Karim Jlassi", "Plombier", 40,
                "+21622333003", "karim.jlassi@urgence.tn", 36.8530, 10.2090, true, R.drawable.ic_water));
        tousLesExperts.add(new Expert("Sami Gharbi", "Réparateur Telecom", 55,
                "+21623444004", "sami.gharbi@urgence.tn", 36.8780, 10.3250, false, R.drawable.ic_wifi));
        tousLesExperts.add(new Expert("Walid Mansouri", "Électricien", 50,
                "+21624555005", "walid.mansouri@urgence.tn", 36.7950, 10.1700, false, R.drawable.ic_bolt));
        tousLesExperts.add(new Expert("Hichem Bouzid", "Technicien climatisation", 70,
                "+21625666006", "hichem.bouzid@urgence.tn", 36.8420, 10.1980, true, R.drawable.ic_snow));
        tousLesExperts.add(new Expert("Nabil Ayari", "Serrurier", 35,
                "+21626777007", "nabil.ayari@urgence.tn", 36.8300, 10.2300, false, R.drawable.ic_lock));
        tousLesExperts.add(new Expert("Slim Khelifi", "Plombier", 65,
                "+21627888008", "slim.khelifi@urgence.tn", 36.8010, 10.1100, false, R.drawable.ic_water));
        tousLesExperts.add(new Expert("Amine Dridi", "Réparateur machine à café", 52,
                "+21628999009", "amine.dridi@urgence.tn", 36.8650, 10.3100, true, R.drawable.ic_coffee));
        tousLesExperts.add(new Expert("Rania Hamdi", "Électricienne", 48,
                "+21629000010", "rania.hamdi@urgence.tn", 36.8400, 10.2700, true, R.drawable.ic_bolt));
        tousLesExperts.add(new Expert("Fares Mejri", "Réparateur Telecom", 30,
                "+21650111011", "fares.mejri@urgence.tn", 36.7700, 10.2200, true, R.drawable.ic_wifi));
        tousLesExperts.add(new Expert("Oussema Chaabane", "Technicien climatisation", 58,
                "+21651222012", "oussema.chaabane@urgence.tn", 36.8920, 10.1860, false, R.drawable.ic_snow));
        tousLesExperts.add(new Expert("Hamza Karray", "Bricoleur multiservices", 25,
                "+21652333013", "hamza.karray@urgence.tn", 36.8200, 10.1900, true, R.drawable.ic_build));
    }
}
