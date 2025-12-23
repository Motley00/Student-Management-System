package beans;


public class Student {
    private String stuId; //学号
    private String name; //姓名
    private String gender; //性别
    private String birthDate; //出生日期
    private String idCard; //身份证号
    private String major; //专业
    private String clazz; //班级
    private String introduction; //自我介绍

    public Student() {
    }

    public Student(String stuId, String name, String gender, String birthDate, String idCard, String major, String clazz, String introduction) {
        this.stuId = stuId;
        this.name = name;
        this.gender = gender;
        this.birthDate = birthDate;
        this.idCard = idCard;
        this.major = major;
        this.clazz = clazz;
        this.introduction = introduction;
    }

    public String getStuId() {
        return stuId;
    }

    public void setStuId(String stuId) {
        this.stuId = stuId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }
}