package model;

import java.applet.Applet;
import java.applet.AudioClip;
import java.util.HashMap;

public enum AudiosLoader {
	INSTANCE;
	private HashMap<String, AudioClip> audioHash = new HashMap<String, AudioClip>();

	public void loadAudio(String name) {
		AudioClip audio = audioHash.get(name);
		if (audio == null) {
			final ClassLoader cl = this.getClass().getClassLoader();
			audio = Applet.newAudioClip(cl.getResource(name));
			audioHash.put(name, audio);
		}
		
		audio.stop();
		audio.play();
	}	
}
