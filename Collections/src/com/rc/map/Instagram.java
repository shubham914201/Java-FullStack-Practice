package com.rc.map;

public class Instagram {
	String name;
	Integer follower;
	Integer following;

	public Instagram(String name, Integer follower, Integer following) {
		super();
		this.name = name;
		this.follower = follower;
		this.following = following;
	}

	@Override
	public String toString() {
		return "Instagram [name=" + name + ", follower=" + follower + ", following=" + following + "]";
	}
}
