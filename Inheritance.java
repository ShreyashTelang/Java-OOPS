class Sports {
	void play() {
		System.out.println("I love playing sports:");
	}
}

class Foothball extends Sports {
	void play() {
		System.out.println("Like foothball.\n");
	}
}

class Basketball extends Sports {
	void play() {
		System.out.println("Like basketball.\n");
	}
}

class Ruby extends Sports {
	void play() {
		System.out.println("Like ruby.\n");
	}
}

public class Inheritance {
    public static void main(String[] args) {
		Sports b = new Basketball();
        b.play();
		Sports f = new Foothball();
        f.play();
		Sports r = new Ruby();
        r.play();
	}
}
