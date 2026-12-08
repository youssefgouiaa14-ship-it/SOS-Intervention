package com.yg.annuaire;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Locale;

/**
 * المحوّل الخاص بقائمة الخبراء (يرث من ArrayAdapter<Expert> كما هو مطلوب)
 */
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // 1. الألوان والأسلوب الافتراضي
    private static final int COULEUR_FOND_DEFAUT = Color.TRANSPARENT;
    private static final int COULEUR_FOND_GRIS = Color.parseColor("#E0E0E0");
    private static final int COULEUR_TARIF_DEFAUT = Color.DKGRAY;
    private static final int COULEUR_TARIF_ROUGE = Color.RED;

    public ExpertAdapter(@NonNull Context context, @NonNull ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 2. إعادة استعمال الواجهة (recycling) أو إنشاء واجهة جديدة
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);

        // 3. ربط العناصر
        ImageView ivIcone = convertView.findViewById(R.id.ivIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View vDispo = convertView.findViewById(R.id.vDispo);

        // 4. ملء البيانات
        ivIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(String.format(Locale.FRANCE, "%.0f DT/h", expert.getTarifHoraire()));

        // 5. نقطة الحالة: خضراء إذا متاح، حمراء إذا غير متاح
        vDispo.setBackgroundResource(expert.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // 6. القاعدة الشرطية: غير متاح و السعر > 50 بشكل صارم
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(COULEUR_FOND_GRIS);
            tvTarif.setTextColor(COULEUR_TARIF_ROUGE);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 7. إرجاع الأسلوب الافتراضي (ضروري بسبب إعادة تدوير الواجهات)
            convertView.setBackgroundColor(COULEUR_FOND_DEFAUT);
            tvTarif.setTextColor(COULEUR_TARIF_DEFAUT);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}
