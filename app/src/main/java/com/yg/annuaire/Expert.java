package com.yg.annuaire;

/**
 * فئة الخبير / العامل
 * تحتوي على كل المعطيات الخاصة بالمتدخل (الاسم، الاختصاص، السعر، الاتصال، الموقع...)
 */
public class Expert {

    // 1. المعطيات الأساسية
    private String nom;
    private String specialite;
    private double tarifHoraire;   // السعر بالساعة بالدينار التونسي (DT)
    private String telephone;
    private String email;
    private double latitude;       // خط العرض
    private double longitude;      // خط الطول
    private boolean estDisponible; // هل الخبير متاح؟
    private int iconeResId;        // معرّف الأيقونة في drawable

    // 2. المُنشئ
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // 3. دوال الاسترجاع (Getters)
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}
