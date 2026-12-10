public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("bitto", 110, 1.2, 2, "NORMAL", 13, 22),
            new Character("htwoem", 150, 1.4, 1, "NORMAL", 19, 32),
    };
    public static final String[][] ALL_SPRITES = {
            new String[] {
                    "     \\)/",
                    "    --v ",
                    "   /r )",
                    "  >r./",
                    " / '  ",
                    "c_/   " // from ms.feng 
            },
            new String[] {
                    "     /--7.       ",
                    "   /  . . l._ .  ",
                    "  |    --    /   ",
                    "/             l  ",
                    "_     _       __ ",
                    "_ __-- ____-___. ", //Mikey
            },
            new String[] {
                "         .-. \\_/ .-.",
                "         \\.-\\/=\\/.-/",
                "      '-./___|=|___\\.-'",
                "     .--| \\|/`\"`\\|/ |--.",
                "    (((_)\\  .---.  /(_)))",
                "     `\\ \\_`-.   .-'_/ /`_",
                "       '.__       __.'(_))",
                "           /     \\     //",
                "          |       |__.'/",
                "          \\       /--'`",
                "jgs   .--,-' .--. '----.",
                "     '----`--'  '--`----'" //Mikey, from ASCII art collection https://asciiart.website/art/6674


                
            }
    };

    public static void main(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
            // TODO: uncomment the next lines when Sprite is implemented...
            // Sprite sprite = new Sprite(ALL_SPRITES[i]);
            // character.setSprite(new Sprite(ALL_SPRITES[i]));
            // System.out.println(character.getSprite());

            // and delete this when Sprite is implemented
            for (String line : ALL_SPRITES[i]) {
                System.out.println(line);
            }
            
        }
    }
}
