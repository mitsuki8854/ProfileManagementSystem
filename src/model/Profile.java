package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Profile {

    private int id;

    private String lastNameJp;
    private String firstNameJp;

    private String lastNameKana;
    private String firstNameKana;

    private String firstNameEn;
    private String lastNameEn;

    private LocalDate birthday;

    private List<String> favoriteFoods;

    private String animalType;


    public Profile() {
        this.favoriteFoods = new ArrayList<>();
    }


    public Profile(
            int id,
            String lastNameJp,
            String firstNameJp,
            String lastNameKana,
            String firstNameKana,
            String firstNameEn,
            String lastNameEn,
            LocalDate birthday,
            List<String> favoriteFoods,
            String animalType) {

        this.id = id;
        this.lastNameJp = lastNameJp;
        this.firstNameJp = firstNameJp;
        this.lastNameKana = lastNameKana;
        this.firstNameKana = firstNameKana;
        this.firstNameEn = firstNameEn;
        this.lastNameEn = lastNameEn;
        this.birthday = birthday;
        this.favoriteFoods = favoriteFoods;
        this.animalType = animalType;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getLastNameJp() {
        return lastNameJp;
    }


    public void setLastNameJp(String lastNameJp) {
        this.lastNameJp = lastNameJp;
    }


    public String getFirstNameJp() {
        return firstNameJp;
    }


    public void setFirstNameJp(String firstNameJp) {
        this.firstNameJp = firstNameJp;
    }


    public String getLastNameKana() {
        return lastNameKana;
    }


    public void setLastNameKana(String lastNameKana) {
        this.lastNameKana = lastNameKana;
    }


    public String getFirstNameKana() {
        return firstNameKana;
    }


    public void setFirstNameKana(String firstNameKana) {
        this.firstNameKana = firstNameKana;
    }


    public String getFirstNameEn() {
        return firstNameEn;
    }


    public void setFirstNameEn(String firstNameEn) {
        this.firstNameEn = firstNameEn;
    }


    public String getLastNameEn() {
        return lastNameEn;
    }


    public void setLastNameEn(String lastNameEn) {
        this.lastNameEn = lastNameEn;
    }


    public LocalDate getBirthday() {
        return birthday;
    }


    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }


    public List<String> getFavoriteFoods() {
        return favoriteFoods;
    }


    public void setFavoriteFoods(List<String> favoriteFoods) {
        this.favoriteFoods = favoriteFoods;
    }


    public String getAnimalType() {
        return animalType;
    }


    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }


    public String getFullNameJp() {
        return lastNameJp + "　" + firstNameJp;
    }


    public String getFullNameKana() {
        return lastNameKana + "　" + firstNameKana;
    }


    public String getFullNameEn() {
        return firstNameEn + " " + lastNameEn;
    }
}