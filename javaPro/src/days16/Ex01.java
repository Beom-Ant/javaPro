package days16;

/**
 * @author beom
 * @date 2026. 12. 14. 오전 9:01:13
 * @subject 
 * @content 
 */
public class Ex01 {
	
	public static void main(String[] args) {
		/*
		 * 1. [깃(Git)]
		 * 2. https://git-scm.com/
		 * 3. 깃 다운로드
		 * 		- Standalone Installer
		 * 			Git for windows/x64 Setup
		 * 4. 깃 설치 여부 확인 
		 * 	  cmd - "git -v // git --version"
		 * 		'git'은(는) 내부 또는 외부 명령, 실행할 수 있는 프로그램, 또는
				배치 파일이 아닙니다.
		 * 5. VS CODE 툴
		 * 		vs CodeUserSetup-x6-1.150.0.exe
		 * 
		 * 6. 사용자 정보
		 * 	 Git을 설치하고 나서 가장 먼저 해야 하는 것은 사용자 이름과 이메일 주소를 설정하는 것이다.
		 *   Git은 커밋할 때마다 이 정보를 사용한다.
		 *   한 번 커밋한 후에는 정보를 변경할 수 없다.
		 *   
		 *   $ git config --global user.name "beom50"
		 *   $ git config --global user.email xxxxxx1xxxxxx@naver.com
		 *   
		 * 7. 설정확인
		 * 	 $ git config --list
		 * 
		 * 8. 폴더 생성
		 * 		1) 집 작업 폴더 - \GitClass\GitTest\Home-Workspace\JavaClass
		 * 		2) 학원 작업 폴더 - \GitClass\GitTest\SiSt-Workspace\JavaClass
		 * 		
		 * 9. Git 저장소 만들기
			 주로 다음 두 가지 중 한 가지 방법으로 Git 저장소를 쓰기 시작한다.
				- 아직 버전관리를 하지 않는 로컬 디렉토리 하나를 선택해서 Git 저장소를 적용하는 방법
				- 다른 어딘가에서 Git 저장소를 Clone 하는 방법
		 * 
		 * 10. javaClass 폴더에서 Git Bash 실행
		 * 		1) user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass
				   $ git version
				   git version 2.56.1.windows.2
				2) user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass
				   $ git init
				   Initialized empty Git repository in C:/Class/GitClass/GitTest/SiSt-Workspace/JavaClass/.git/
				   user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass (main)
		 * 
		 * 11.user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass
				$ git init
				Initialized empty Git repository in C:/Class/GitClass/GitTest/SiSt-Workspace/JavaClass/.git/
				
				user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass (main)
				$ explorer .git
				
				user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass (main)
				$ ls -a
				./  ../  .git/
				
				user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass (main)
				$ ls -a
				./     .metadata/  Hello.class  Hi.java     Recorder/     Test.class
				../    Food.class  Hello.java   Name.class  Sample.class  Test.java
				.git/  Food.java   Hi.class     Name.java   Sample.java   javaPro/
				
				user@DESKTOP-2RVA55S UCRT64 /c/Class/GitClass/GitTest/SiSt-Workspace/JavaClass (main)
				$ git status
				On branch main
				
				No commits yet
				
				Untracked files:
				  (use "git add <file>..." to include in what will be committed)
				        .metadata/
				        Food.class
				        Food.java
				        Hello.class
				        Hello.java
				        Hi.class
				        Hi.java
				        Name.class
				        Name.java
				        Recorder/
				        Sample.class
				        Sample.java
				        Test.class
				        Test.java
				        javaPro/
				
				nothing added to commit but untracked files present (use "git add" to track)
				
			
			12. GitHub 계정 생성
			13. Remote 원격 저장소 - javaPro
				[…or create a new repository on the command line]
					echo "# javaPro" >> README.md
					git init
					git add README.md
					git commit -m "first commit"
					git branch -M main
					git remote add origin https://github.com/Beom-Ant/javaPro.git
					git push -u origin main
					
				[…or push an existing repository from the command line]
					git remote add origin https://github.com/Beom-Ant/javaPro.git
					git branch -M main
					git push -u origin main
					
			13-1. Remote 원격 저장소 - javaPro2
				[…or create a new repository on the command line]
					echo "# javaPro2" >> README.md
					git init
					git add README.md
					git commit -m "first commit"
					git branch -M main
					git remote add origin https://github.com/Beom-Ant/javaPro2.git
					git push -u origin main
					
				[…or push an existing repository from the command line]
					git remote add origin https://github.com/Beom-Ant/javaPro2.git
					git branch -M main
					git push -u origin main
					 */		
					 
					
			
				}
			
			}
