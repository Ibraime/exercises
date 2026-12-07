import com.data.DataConnection;
import com.db4o.ObjectContainer;
import com.domain.Colors;


public class DataCreation {

	private static ObjectContainer db = DataConnection.getInstance();
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Colors c1 = new Colors("blue");
		Colors c2 = new Colors("red");
		Colors c3 = new Colors("cyan");
		Colors c4 = new Colors("white");
		Colors c5 = new Colors("black");
		Colors c6 = new Colors("gray");
		Colors c7 = new Colors("pink");
		Colors c8 = new Colors("yellow");
		Colors c9 = new Colors("orange");
		Colors c10 = new Colors("magenta");
		Colors c11 = new Colors("green");
		db.store(c1); db.store(c2); db.store(c3); db.store(c4); db.store(c5); db.store(c6);
		db.store(c7); db.store(c8); db.store(c9); db.store(c10); db.store(c11);
		
	}

}
