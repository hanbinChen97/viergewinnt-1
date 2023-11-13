package model;

public enum AudioEnum {
	CLICK("audios/Metal Click.wav"),DROP("audios/coin_drop.wav"),CLAP("audios/applause.wav");
	private final String name;
	
	private AudioEnum(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}
