public class ProfileManager {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}

// import java.text.Collator;

// import java.time.LocalDate;
// import java.time.MonthDay;

// import java.util.ArrayList;
// import java.util.Comparator;
// import java.util.List;
// import java.util.Locale;

// import model.Profile;

// import util.CsvManager;
// import util.FileExportManager;


// public class ProfileManager {

//     private final List<Profile> profiles;


//     public ProfileManager() {

//         this.profiles =
//                 CsvManager.loadProfiles();
//     }


//     public List<Profile> getProfiles() {

//         return new ArrayList<>(
//                 profiles
//         );
//     }


//     public void addProfile(
//             Profile profile) {

//         int newId =
//                 generateNewId();


//         profile.setId(
//                 newId
//         );


//         profiles.add(
//                 profile
//         );


//         save();


//         System.out.println(
//                 "プロフィールを登録しました。"
//         );
//     }


//     private int generateNewId() {

//         int maxId = 0;


//         for (Profile profile : profiles) {

//             if (
//                 profile.getId() > maxId
//             ) {

//                 maxId =
//                         profile.getId();
//             }
//         }


//         return maxId + 1;
//     }


//     public Profile findById(
//             int id) {

//         for (Profile profile : profiles) {

//             if (
//                 profile.getId() == id
//             ) {

//                 return profile;
//             }
//         }


//         return null;
//     }


//     public List<Profile> search(
//             String keyword) {

//         List<Profile> results =
//                 new ArrayList<>();


//         String lowerKeyword =
//                 keyword.toLowerCase();


//         for (Profile profile : profiles) {

//             boolean japaneseName =
//                     profile
//                         .getFullNameJp()
//                         .contains(keyword);


//             boolean kanaName =
//                     profile
//                         .getFullNameKana()
//                         .contains(keyword);


//             boolean englishFirstName =
//                     profile
//                         .getFirstNameEn()
//                         .toLowerCase()
//                         .contains(lowerKeyword);


//             boolean englishLastName =
//                     profile
//                         .getLastNameEn()
//                         .toLowerCase()
//                         .contains(lowerKeyword);


//             boolean foodMatch =
//                     false;


//             for (
//                 String food :
//                 profile.getFavoriteFoods()
//             ) {

//                 if (
//                     food.contains(keyword)
//                 ) {

//                     foodMatch = true;

//                     break;
//                 }
//             }


//             if (
//                 japaneseName
//                 || kanaName
//                 || englishFirstName
//                 || englishLastName
//                 || foodMatch
//             ) {

//                 results.add(profile);
//             }
//         }


//         return results;
//     }


//     public boolean updateProfile(
//             Profile updatedProfile) {

//         Profile oldProfile =
//                 findById(
//                         updatedProfile.getId()
//                 );


//         if (oldProfile == null) {

//             return false;
//         }


//         oldProfile.setLastNameJp(
//                 updatedProfile.getLastNameJp()
//         );


//         oldProfile.setFirstNameJp(
//                 updatedProfile.getFirstNameJp()
//         );


//         oldProfile.setLastNameKana(
//                 updatedProfile.getLastNameKana()
//         );


//         oldProfile.setFirstNameKana(
//                 updatedProfile.getFirstNameKana()
//         );


//         oldProfile.setFirstNameEn(
//                 updatedProfile.getFirstNameEn()
//         );


//         oldProfile.setLastNameEn(
//                 updatedProfile.getLastNameEn()
//         );


//         oldProfile.setBirthday(
//                 updatedProfile.getBirthday()
//         );


//         oldProfile.setFavoriteFoods(
//                 updatedProfile.getFavoriteFoods()
//         );


//         oldProfile.setAnimalType(
//                 updatedProfile.getAnimalType()
//         );


//         save();


//         return true;
//     }


//     public boolean deleteProfile(
//             int id) {

//         Profile target =
//                 findById(id);


//         if (target == null) {

//             return false;
//         }


//         profiles.remove(
//                 target
//         );


//         save();


//         return true;
//     }


//     /*
//      * 50音順
//      *
//      * 漢字ではなく、
//      *
//      * 苗字かな
//      * ↓
//      * 名前かな
//      *
//      * の順番で比較する。
//      */
//     public List<Profile> sortByName() {

//         List<Profile> sorted =
//                 new ArrayList<>(
//                         profiles
//                 );


//         Collator japaneseCollator =
//                 Collator.getInstance(
//                         Locale.JAPANESE
//                 );


//         Comparator<Profile> comparator =
//                 (profile1, profile2) -> {

//                     int lastNameResult =
//                             japaneseCollator.compare(
//                                     profile1.getLastNameKana(),
//                                     profile2.getLastNameKana()
//                             );


//                     if (lastNameResult != 0) {

//                         return lastNameResult;
//                     }


//                     return japaneseCollator.compare(
//                             profile1.getFirstNameKana(),
//                             profile2.getFirstNameKana()
//                     );
//                 };


//         sorted.sort(
//                 comparator
//         );


//         return sorted;
//     }


//     /*
//      * 1月1日
//      * ↓
//      * 12月31日
//      *
//      * の誕生日順
//      */
//     public List<Profile> sortByBirthday() {

//         List<Profile> sorted =
//                 new ArrayList<>(
//                         profiles
//                 );


//         sorted.sort(
//                 Comparator.comparing(
//                         profile ->
//                                 MonthDay.from(
//                                         profile.getBirthday()
//                                 )
//                 )
//         );


//         return sorted;
//     }


//     public boolean isBirthdayWithinOneMonth(
//             Profile profile) {

//         LocalDate today =
//                 LocalDate.now();


//         LocalDate birthday =
//                 profile.getBirthday();


//         LocalDate nextBirthday =
//                 birthday.withYear(
//                         today.getYear()
//                 );


//         if (
//             nextBirthday.isBefore(today)
//         ) {

//             nextBirthday =
//                     nextBirthday.plusYears(1);
//         }


//         LocalDate oneMonthLater =
//                 today.plusMonths(1);


//         return
//                 !nextBirthday.isBefore(today)
//                 &&
//                 !nextBirthday.isAfter(
//                         oneMonthLater
//                 );
//     }


//     public void exportCsv(
//             String fileName) {

//         FileExportManager.export(
//                 profiles,
//                 fileName
//         );
//     }


//     private void save() {

//         CsvManager.saveProfiles(
//                 profiles
//         );
//     }
// }