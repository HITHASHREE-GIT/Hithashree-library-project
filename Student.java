package librarymanagementsystem;

public class Student {
	
	    public int studentId;
	    public String name;
	    public String course;
	    
	    public int getStudentId() {
			return studentId;
		}

		public void setStudentId(int studentId) {
			this.studentId = studentId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getCourse() {
			return course;
		}

		public void setCourse(String course) {
			this.course = course;
		}

		
	    
	    public Student(int studentId, String name, String course) {
			this.studentId = studentId;
			this.name = name;
			this.course = course;
		}
		

}
