package main;

import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Profile;

import service.ProfileManager;


public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);


    private static final ProfileManager manager =
            new ProfileManager();


    public static void main(
            String[] args) {

        while (true) {

            showMenu();


            String command =
                    scanner
                        .nextLine()
                        .trim();


            switch (command) {

                case "1" ->
                        showProfiles(
                                manager.getProfiles()
                        );


                case "2" ->
                        searchProfile();


                case "3" ->
                        registerProfile();


                case "4" ->
                        updateProfile();


                case "5" ->
                        deleteProfile();


                case "6" ->
                        sortMenu();


                case "7" ->
                        exportCsv();


                case "0" -> {

                    System.out.println(
                            "システムを終了します。"
                    );

                    scanner.close();

                    return;
                }


                default ->
                        System.out.println(
                                "0～7を入力してください。"
                        );
            }
        }
    }


    private static void showMenu() {

        System.out.println();

        System.out.println(
                "================================="
        );

        System.out.println(
                " クラスプロフィール管理システム"
        );

        System.out.println(
                "================================="
        );

        System.out.println(
                "1. 全プロフィール閲覧"
        );

        System.out.println(
                "2. キーワード検索"
        );

        System.out.println(
                "3. プロフィール新規登録"
        );

        System.out.println(
                "4. プロフィール更新"
        );

        System.out.println(
                "5. プロフィール削除"
        );

        System.out.println(
                "6. 並び替え"
        );

        System.out.println(
                "7. CSV出力"
        );

        System.out.println(
                "0. 終了"
        );

        System.out.println(
                "================================="
        );

        System.out.print(
                "選択してください："
        );
    }


    private static void registerProfile() {

        System.out.println();

        System.out.println(
                "【プロフィール新規登録】"
        );


        String lastNameJp =
                inputName(
                        "苗字："
                );


        String firstNameJp =
                inputName(
                        "名前："
                );


        String lastNameKana =
                inputKana(
                        "苗字かな："
                );


        String firstNameKana =
                inputKana(
                        "名前かな："
                );


        String firstNameEn =
                inputEnglishName(
                        "First Name："
                );


        String lastNameEn =
                inputEnglishName(
                        "Last Name："
                );


        LocalDate birthday =
                inputBirthday();


        List<String> foods =
                inputFoods();


        String animalType =
                inputAnimalType();


        Profile profile =
                new Profile(
                        0,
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


        manager.addProfile(
                profile
        );
    }


    private static void searchProfile() {

        System.out.print(
                "検索キーワード："
        );


        String keyword =
                scanner
                    .nextLine()
                    .trim();


        List<Profile> results =
                manager.search(
                        keyword
                );


        showProfiles(
                results
        );
    }


    private static void updateProfile() {

        List<Profile> profiles =
                manager.getProfiles();


        if (profiles.isEmpty()) {

            System.out.println(
                    "プロフィールが登録されていません。"
            );

            return;
        }


        showProfiles(
                profiles
        );


        System.out.print(
                "更新するプロフィールのID："
        );


        int id =
                inputInt();


        Profile target =
                manager.findById(
                        id
                );


        if (target == null) {

            System.out.println(
                    "該当するIDがありません。"
            );

            return;
        }


        System.out.println();

        System.out.println(
                "新しいプロフィールを入力してください。"
        );


        String lastNameJp =
                inputName(
                        "苗字："
                );


        String firstNameJp =
                inputName(
                        "名前："
                );


        String lastNameKana =
                inputKana(
                        "苗字かな："
                );


        String firstNameKana =
                inputKana(
                        "名前かな："
                );


        String firstNameEn =
                inputEnglishName(
                        "First Name："
                );


        String lastNameEn =
                inputEnglishName(
                        "Last Name："
                );


        LocalDate birthday =
                inputBirthday();


        List<String> foods =
                inputFoods();


        String animalType =
                inputAnimalType();


        Profile updatedProfile =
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


        boolean result =
                manager.updateProfile(
                        updatedProfile
                );


        if (result) {

            System.out.println(
                    "プロフィールを更新しました。"
            );

        } else {

            System.out.println(
                    "プロフィールの更新に失敗しました。"
            );
        }
    }


    private static void deleteProfile() {

        List<Profile> profiles =
                manager.getProfiles();


        if (profiles.isEmpty()) {

            System.out.println(
                    "プロフィールが登録されていません。"
            );

            return;
        }


        showProfiles(
                profiles
        );


        System.out.print(
                "削除するプロフィールのID："
        );


        int id =
                inputInt();


        Profile target =
                manager.findById(
                        id
                );


        if (target == null) {

            System.out.println(
                    "該当するIDがありません。"
            );

            return;
        }


        System.out.println();

        System.out.println(
                target.getFullNameJp()
                + " さんを削除しますか？"
        );


        System.out.print(
                "yes / no："
        );


        String answer =
                scanner
                    .nextLine()
                    .trim();


        if (
            answer.equalsIgnoreCase(
                    "yes"
            )
        ) {

            boolean result =
                    manager.deleteProfile(
                            id
                    );


            if (result) {

                System.out.println(
                        "プロフィールを削除しました。"
                );

            } else {

                System.out.println(
                        "削除に失敗しました。"
                );
            }


        } else {

            System.out.println(
                    "削除をキャンセルしました。"
            );
        }
    }


    private static void sortMenu() {

        System.out.println();

        System.out.println(
                "【並び替え】"
        );

        System.out.println(
                "1. 名前50音順"
        );

        System.out.println(
                "2. 誕生日順"
        );

        System.out.print(
                "選択："
        );


        String input =
                scanner
                    .nextLine()
                    .trim();


        switch (input) {

            case "1" -> {

                System.out.println();

                System.out.println(
                        "【名前50音順】"
                );

                showProfiles(
                        manager.sortByName()
                );
            }


            case "2" -> {

                System.out.println();

                System.out.println(
                        "【誕生日順】"
                );

                showProfiles(
                        manager.sortByBirthday()
                );
            }


            default ->
                    System.out.println(
                            "1または2を入力してください。"
                    );
        }
    }


    private static void exportCsv() {

        System.out.print(
                "出力するファイル名："
        );


        String fileName =
                scanner
                    .nextLine()
                    .trim();


        if (fileName.isBlank()) {

            fileName =
                    "profiles_export.csv";
        }


        if (
            !fileName
                .toLowerCase()
                .endsWith(".csv")
        ) {

            fileName =
                    fileName + ".csv";
        }


        manager.exportCsv(
                fileName
        );
    }


    private static void showProfiles(
            List<Profile> profiles) {

        if (profiles.isEmpty()) {

            System.out.println(
                    "プロフィールがありません。"
            );

            return;
        }


        for (Profile profile : profiles) {

            printProfile(
                    profile
            );
        }
    }


    private static void printProfile(
            Profile profile) {

        System.out.println();

        System.out.println(
                "---------------------------------"
        );


        if (
            manager.isBirthdayWithinOneMonth(
                    profile
            )
        ) {

            System.out.println(
                    "★ 1か月以内に誕生日です ★"
            );
        }


        System.out.println(
                "ID："
                + profile.getId()
        );


        System.out.println(
                "氏名："
                + profile.getFullNameJp()
        );


        System.out.println(
                "ふりがな："
                + profile.getFullNameKana()
        );


        System.out.println(
                "英語名："
                + profile.getFullNameEn()
        );


        System.out.println(
                "誕生日："
                + profile.getBirthday()
        );


        System.out.println(
                "好きな食べ物："
                + String.join(
                        "、",
                        profile.getFavoriteFoods()
                )
        );


        String animal =
                switch (
                    profile.getAnimalType()
                ) {

                    case "DOG" ->
                            "犬派";

                    case "CAT" ->
                            "猫派";

                    default ->
                            "不明";
                };


        System.out.println(
                "犬派・猫派："
                + animal
        );
    }


    private static String inputName(
            String message) {

        while (true) {

            System.out.print(
                    message
            );


            String input =
                    scanner
                        .nextLine()
                        .trim();


            if (
                !input.isBlank()
                &&
                input.length() <= 10
            ) {

                return input;
            }


            System.out.println(
                    "1～10文字以内で入力してください。"
            );
        }
    }


    /*
     * ひらがなのみ入力可能
     */
    private static String inputKana(
            String message) {

        while (true) {

            System.out.print(
                    message
            );


            String input =
                    scanner
                        .nextLine()
                        .trim();


            if (
                input.matches(
                        "[ぁ-ゖー]{1,20}"
                )
            ) {

                return input;
            }


            System.out.println(
                    "ひらがな1～20文字以内で入力してください。"
            );
        }
    }


    private static String inputEnglishName(
            String message) {

        while (true) {

            System.out.print(
                    message
            );


            String input =
                    scanner
                        .nextLine()
                        .trim();


            if (
                input.matches(
                        "[A-Za-z]{1,20}"
                )
            ) {

                return input;
            }


            System.out.println(
                    "半角英字1～20文字以内で入力してください。"
            );
        }
    }


    private static LocalDate inputBirthday() {

        DateTimeFormatter formatter =
                DateTimeFormatter
                    .ofPattern(
                            "uuuuMMdd"
                    )
                    .withResolverStyle(
                            ResolverStyle.STRICT
                    );


        while (true) {

            System.out.print(
                    "誕生日（例：20010425）："
            );


            String input =
                    scanner
                        .nextLine()
                        .trim();


            try {

                return LocalDate.parse(
                        input,
                        formatter
                );


            } catch (
                    DateTimeParseException e
            ) {

                System.out.println(
                        "正しい8桁の日付を入力してください。"
                );
            }
        }
    }


    private static List<String> inputFoods() {

        List<String> foods =
                new ArrayList<>();


        System.out.println();

        System.out.println(
                "好きな食べ物を入力してください。"
        );

        System.out.println(
                "入力を終了する場合は exit"
        );


        while (true) {

            System.out.print(
                    "食べ物："
            );


            String food =
                    scanner
                        .nextLine()
                        .trim();


            if (
                food.equalsIgnoreCase(
                        "exit"
                )
            ) {

                break;
            }


            if (food.isBlank()) {

                System.out.println(
                        "空欄は入力できません。"
                );

                continue;
            }


            if (food.length() > 50) {

                System.out.println(
                        "50文字以内で入力してください。"
                );

                continue;
            }


            if (
                food.contains(",")
                ||
                food.contains("/")
            ) {

                System.out.println(
                        "「,」と「/」は使用できません。"
                );

                continue;
            }


            foods.add(
                    food
            );
        }


        return foods;
    }


    private static String inputAnimalType() {

        while (true) {

            System.out.println();

            System.out.println(
                    "1. 犬派"
            );

            System.out.println(
                    "2. 猫派"
            );

            System.out.print(
                    "選択："
            );


            String input =
                    scanner
                        .nextLine()
                        .trim();


            switch (input) {

                case "1" -> {

                    return "DOG";
                }


                case "2" -> {

                    return "CAT";
                }


                default ->
                        System.out.println(
                                "1または2を入力してください。"
                        );
            }
        }
    }


    private static int inputInt() {

        while (true) {

            String input =
                    scanner
                        .nextLine()
                        .trim();


            try {

                return Integer.parseInt(
                        input
                );


            } catch (
                    NumberFormatException e
            ) {

                System.out.print(
                        "整数を入力してください："
                );
            }
        }
    }
}