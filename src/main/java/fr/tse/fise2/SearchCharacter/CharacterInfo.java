package fr.tse.fise2.SearchCharacter;


public class CharacterInfo {
    private final String heroName;
    private final String realName;
    private final String aliases;
    private final String photoUrl;
    private final String birthDate;
    private final String shortDescription;
    private final int issueCount;
    private final String publisherName;
    private final String publisherImage;


    public CharacterInfo(String heroName, String realName, String aliases, String photoUrl, String birthDate,
                         String shortDescription, int issueCount, String publisherName, String publisherImage
                         ) {
        this.heroName = heroName;
        this.realName = realName;
        this.aliases = aliases;
        this.photoUrl = photoUrl;
        this.birthDate = birthDate;
        this.shortDescription = shortDescription;
        this.issueCount = issueCount;
        this.publisherName = publisherName;
        this.publisherImage = publisherImage; }
        

    public String getHeroName() {
        return heroName;
    }

    public String getRealName() {
        return realName;
    }

    public String getAliases() {
        return aliases;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public int getIssueCount() {
        return issueCount;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public String getPublisherImage() {
        return publisherImage;
    }

    

    @Override
    public String toString() {
        return "CharacterInfo{" +
                "heroName='" + heroName + '\'' +
                ", realName='" + realName + '\'' +
                ", aliases='" + aliases + '\'' +
                ", photoUrl='" + photoUrl + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", shortDescription='" + shortDescription + '\'' +
                ", issueCount=" + issueCount +
                ", publisherName='" + publisherName + '\'' +
                ", publisherImage='" + publisherImage + '\'' +
               
                '}';
    }
}
