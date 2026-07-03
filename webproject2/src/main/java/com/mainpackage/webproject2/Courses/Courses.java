    package com.mainpackage.webproject2.Courses;

    import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
    import com.fasterxml.jackson.annotation.JsonProperty;
    import com.mainpackage.webproject2.Professors.Professors;
    import jakarta.persistence.*;


    @Entity
    @Table(name = "courses")
    public class Courses {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "name", unique = true , nullable = false)
        private String name;

        @Column(name ="requiredSubject")
        @JsonProperty("required_subject")
        private boolean requiredSubject;

        @Column(name = "passPercent")
        private int passPercent;

        @Column(name = "bookName",unique = true,nullable = false)
        private String bookName;

        @ManyToOne
        @JoinColumn( name ="professorsUsername ")
        @JsonIgnoreProperties("coursesList")
        private Professors professorsUsername;

        @Column(name = "semester",nullable = false)
         private int semester;

       public Courses(String name , boolean requiredSubject , int passPercent , String bookName, Professors professorsUsername,int semester){
           this.name = name;
           this.requiredSubject = requiredSubject;
           this.passPercent = passPercent;
           this.bookName = bookName;
           this.professorsUsername = professorsUsername;
           this.semester = semester;
       }

        public Courses() {

        }

        //getters


        public Long getId() {
            return id;
        }

        public String getName(){
            return name;
        }

        public boolean isRequiredSubject() {
            return requiredSubject;
        }

        public int getPassPercent() {
            return passPercent;
        }

        public String getBookName() {
            return bookName;
        }

        public Professors getProfessorsUsername() {
            return professorsUsername;
        }

        public int getSemester() {
            return semester;
        }

        //setters


        public void setId(Long id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setRequiredSubject(boolean requiredSubject) {
            this.requiredSubject = requiredSubject;
        }

        public void setPassPercent(int passPercent) {
            this.passPercent = passPercent;
        }

        public void setBookName(String bookName) {
            this.bookName = bookName;
        }

        public void setProfessors(Professors professorsUsername) {
            this.professorsUsername = professorsUsername;
        }

        public void setSemester(int semester) {
            this.semester = semester;
        }
    }
