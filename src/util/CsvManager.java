package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import model.Profile;


public class CsvManager {

    private static final String FILE_PATH =
            "data/profiles.csv";


    public static void saveProfiles(
            List<Profile> profiles) {

        File file = new File(FILE_PATH);

        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }


        try (
            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(file)
                    )
        ) {

            writer.write(
                    "id,"
                    + "lastNameJp,"
                    + "firstNameJp,"
                    + "lastNameKana,"
                    + "firstNameKana,"
                    + "firstNameEn,"
                    + "lastNameEn,"
                    + "birthday,"
                    + "favoriteFoods,"
                    + "animalType"
            );

            writer.newLine();


            for (Profile profile : profiles) {

                String foods =
                        String.join(
                                "/",
                                profile.getFavoriteFoods()
                        );


                String line =
                        profile.getId()
                        + ","
                        + profile.getLastNameJp()
                        + ","
                        + profile.getFirstNameJp()
                        + ","
                        + profile.getLastNameKana()
                        + ","
                        + profile.getFirstNameKana()
                        + ","
                        + profile.getFirstNameEn()
                        + ","
                        + profile.getLastNameEn()
                        + ","
                        + profile.getBirthday()
                        + ","
                        + foods
                        + ","
                        + profile.getAnimalType();


                writer.write(line);
                writer.newLine();
            }


        } catch (IOException e) {

            System.out.println(
                    "CSVファイルの保存に失敗しました。"
            );

            e.printStackTrace();
        }
    }


    public static List<Profile> loadProfiles() {

        List<Profile> profiles =
                new ArrayList<>();


        File file =
                new File(FILE_PATH);


        if (!file.exists()) {

            return profiles;
        }


        try (
            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file)
                    )
        ) {

            String line;

            boolean firstLine = true;


            while (
                (line = reader.readLine()) != null
            ) {

                if (firstLine) {

                    firstLine = false;

                    continue;
                }


                if (line.isBlank()) {

                    continue;
                }


                String[] data =
                        line.split(",", -1);


                if (data.length < 10) {

                    System.out.println(
                            "CSVのデータ形式が不正です。"
                    );

                    continue;
                }


                int id =
                        Integer.parseInt(
                                data[0]
                        );


                String lastNameJp =
                        data[1];


                String firstNameJp =
                        data[2];


                String lastNameKana =
                        data[3];


                String firstNameKana =
                        data[4];


                String firstNameEn =
                        data[5];


                String lastNameEn =
                        data[6];


                LocalDate birthday =
                        LocalDate.parse(
                                data[7]
                        );


                List<String> foods =
                        new ArrayList<>();


                if (!data[8].isBlank()) {

                    foods.addAll(
                            Arrays.asList(
                                    data[8]
                                            .split("/")
                            )
                    );
                }


                String animalType =
                        data[9];


                Profile profile =
                        new Profile(
                                id,
                                lastNameJp,
                                firstNameJp,
                                lastNameKana,
                                firstNameKana,
                                firstNameEn,
                                lastNameEn,
                                birthday,
                                foods,
                                animalType
                        );


                profiles.add(profile);
            }


        } catch (IOException e) {

            System.out.println(
                    "CSVファイルの読み込みに失敗しました。"
            );

            e.printStackTrace();


        } catch (Exception e) {

            System.out.println(
                    "CSVのデータ形式が正しくありません。"
            );

            e.printStackTrace();
        }


        return profiles;
    }
}