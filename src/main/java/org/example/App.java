package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    int lastId = 0;

    List<Motivation> motivations = new ArrayList<Motivation>();

    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("== 명언 앱 실행 ==");

        while (true) {
            System.out.print("명령어 ) ");
            String cmd = sc.nextLine().trim();

            if (cmd.equals("종료")) {
                System.out.println("명언 앱을 종료합니다.");
                break;
            } else if (cmd.length() == 0) {
                System.out.println("명령어를 입력하세요.");
                continue;
            }

            if (cmd.equals("등록")) {
                int id = lastId + 1;
                String content = "";
                String author = "";

                while (true) {
                    System.out.print("명언 : ");
                    content = sc.nextLine().trim();

                    if (content.length() == 0) {
                        System.out.println("내용을 입력하세요.");
                        continue;
                    }
                    break;
                }

                while (true) {
                    System.out.print("작가 : ");
                    author = sc.nextLine().trim();

                    if (author.length() == 0) {
                        System.out.println("내용을 입력하세요.");
                        continue;
                    }
                    break;
                }

                LocalDateTime regDate = LocalDateTime.now();

                motivations.add(new Motivation(id, content, author, regDate));

                System.out.println(id + "번 명언이 등록되었습니다.");

                lastId++;
            }

            else if (cmd.equals("목록")) {
                System.out.println("번호  /  작가  /  명언");
                System.out.println("=".repeat(30));

                if (motivations.isEmpty()) {
                    System.out.println("등록된 명언이 없습니다");
                }

                for (int i = motivations.size() - 1; i >= 0; i--) {
                    Motivation listMotivation = motivations.get(i);
                    System.out.printf("%d  /  %s  /  %s   \n", listMotivation.getId(), listMotivation.getAuthor(), listMotivation.getContent());
                }

            }

            else if (cmd.startsWith("수정")) {
                String[] cmdBits = cmd.split("id=");

                if (cmdBits.length != 2) {
                    System.out.println("명령어를 입력해주세요");
                    continue;
                }

                int id = Integer.parseInt(cmdBits[1]);

                Motivation foundMotivation = null;

                foundMotivation = findById(id);

                if (foundMotivation == null) {
                    System.out.println(id + "번 명언은 존재하지 않습니다.");
                    continue;
                }

                System.out.println("명언(기존) :" + foundMotivation.getContent());
                System.out.println("작가(기존) :" + foundMotivation.getAuthor());

                String editContent = "";
                String editAuthor = "";

                while (true) {
                    System.out.print("명언 : ");
                    editContent = sc.nextLine().trim();

                    if (editContent.length() == 0) {
                        System.out.println("내용을 입력하세요.");
                        continue;
                    }
                    break;
                }

                while (true) {
                    System.out.print("작가 : ");
                    editAuthor = sc.nextLine().trim();

                    if (editAuthor.length() == 0) {
                        System.out.println("내용을 입력하세요.");
                        continue;
                    }
                    break;
                }

                foundMotivation.setContent(editContent);
                foundMotivation.setAuthor(editAuthor);
                foundMotivation.setRegDate(LocalDateTime.now());

                System.out.println(id + "번 명언이 수정되었습니다.");
            }

            else if (cmd.startsWith("상세보기")) {
                String[] cmdBits = cmd.split("id=");

                if (cmdBits.length != 2) {
                    System.out.println("명령어를 입력해주세요");
                    continue;
                }

                int id = Integer.parseInt(cmdBits[1]);

                Motivation foundMotivation = null;

                foundMotivation = findById(id);

                if (foundMotivation == null) {
                    System.out.println(id + "번 명언은 존재하지 않습니다.");
                    continue;
                } else {
                    System.out.println("번호 : " + foundMotivation.getId());
                    System.out.println("날짜 : " + foundMotivation.getRegDate());
                    System.out.println("작가 : " + foundMotivation.getAuthor());
                    System.out.println("내용 : " + foundMotivation.getContent());
                    continue;
                }

            }

            else if (cmd.startsWith("삭제")) {
                String[] cmdBits = cmd.split("id=");

                if (cmdBits.length != 2) {
                    System.out.println("명령어를 입력해주세요");
                    continue;
                }

                int id = Integer.parseInt(cmdBits[1]);

                Motivation foundMotivation = null;

                foundMotivation = findById(id);

                if (foundMotivation == null) {
                    System.out.println(id + "번 명언은 존재하지 않습니다.");
                    continue;
                } else {
                    motivations.remove(foundMotivation);
                    System.out.println(id + "번 명언이 삭제되었습니다.");
                }

            }

            else {
                System.out.println("명령어를 입력하세요");
                continue;
            }

        }
    }

    private Motivation findById(int id) {
        for (Motivation motivation : motivations) {
            if (motivation.getId() == id) {
                return motivation;
            }

        }
        return null;
    }
}
