public class Hello {

    static void main() {

        String[] greetings = {
                "English: Hello, World",
                "Spanish: Hola, mundo",
                "French: Bonjour, le monde",
                "German: Hallo, Welt",
                "Greek: Γειά σου, κόσμε",
                "Japanese: こんにちは、世界",
                "Chinese: 你好，世界"
        };

        for (String greeting : greetings) {
            System.out.println(greeting);
        }
    }
}
