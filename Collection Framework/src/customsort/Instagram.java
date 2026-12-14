package customsort;

public class Instagram {
	  String username;
      int followers;
      Integer following;
	public Instagram(String username, Integer followers, Integer following) {
		super();
		this.username = username;
		this.followers = followers;
		this.following = following;
	}
	@Override
	public String toString() {
		return "Instagram [username=" + username + ", followers=" + followers + ", following=" + following + "]";
	}
      
      
}
