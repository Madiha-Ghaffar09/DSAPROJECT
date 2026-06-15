import javax.swing.*;
import java.awt.*;

public class LikePostFrame extends JFrame {

    public LikePostFrame() {

        setTitle("Like Posts");
        setSize(700,550);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        area.setBackground(
                new Color(245,248,255)
        );

        PostManager manager = new PostManager();

        CustomLinkedList<Post> posts =
                manager.getPosts();

        StringBuilder sb =
                new StringBuilder();

        sb.append("❤️ AVAILABLE POSTS ❤️\n\n");

        for(int i=0;i<posts.size();i++){

            Post p = posts.get(i);

            sb.append("🆔 Post ID: ")
                    .append(i)
                    .append("\n");

            sb.append("👤 User: ")
                    .append(p.getUsername())
                    .append("\n");

            sb.append("📝 Post: ")
                    .append(p.getContent())
                    .append("\n");

            sb.append("❤️ Likes: ")
                    .append(p.getLikes())
                    .append("\n");

            sb.append("━━━━━━━━━━━━━━━━━━━━━━\n");
        }

        area.setText(sb.toString());

        JScrollPane pane =
                new JScrollPane(area);

        add(pane);

        setVisible(true);

        String input =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Post ID To Like:"
                );

        try{

            int id =
                    Integer.parseInt(input);

            manager.likePost(id);

            JOptionPane.showMessageDialog(
                    this,
                    "❤️ Post Liked Successfully!"
            );

        }catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    "❌ Invalid Post ID!"
            );
        }
    }
}