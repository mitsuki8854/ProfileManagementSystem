package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import java.util.List;

import model.Profile;


public class FileExportManager {


    public static void export(
            List<Profile> profiles,
            String fileName) {

        try (
            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(fileName)
                    )
        ) {

            writer.write(
                    "ID,"
                    + "氏名,"
                    + "ふりがな,"
                    + "英語名,"
                    + "誕生日,"
                    + "好きな食べ物,"
                    + "犬派猫派"
            );

            writer.newLine();


            for (Profile profile : profiles) {

                String foods =
                        String.join(
                                "/",
                                profile.getFavoriteFoods()
                        );


                String animal =
                        switch (
                            profile.getAnimalType()
                        ) {

                            case "DOG" -> "犬派";

                            case "CAT" -> "猫派";

                            default -> "不明";
                        };


                writer.write(
                        profile.getId()
                        + ","
                        + profile.getFullNameJp()
                        + ","
                        + profile.getFullNameKana()
                        + ","
                        + profile.getFullNameEn()
                        + ","
                        + profile.getBirthday()
                        + ","
                        + foods
                        + ","
                        + animal
                );

                writer.newLine();
            }


            System.out.println(
                    "CSVファイルを出力しました。"
            );


        } catch (IOException e) {

            System.out.println(
                    "CSVファイルの出力に失敗しました。"
            );

            e.printStackTrace();
        }
    }
}