package kickstart.user.data;

import org.junit.jupiter.api.Test;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class CustomerBettingGroupIDTest {

	@Test
	void testSerialization() throws IOException, ClassNotFoundException {
		CustomerBettingGroupID originalID = new CustomerBettingGroupID();
		originalID.customer = 1L;
		originalID.bettingGroup = 2L;

		ByteArrayOutputStream byteOutStream = new ByteArrayOutputStream();
		ObjectOutputStream outStream = new ObjectOutputStream(byteOutStream);
		outStream.writeObject(originalID);

		ByteArrayInputStream byteInStream = new ByteArrayInputStream(byteOutStream.toByteArray());
		ObjectInputStream inStream = new ObjectInputStream(byteInStream);
		CustomerBettingGroupID deserializedID = (CustomerBettingGroupID) inStream.readObject();

		assertEquals(originalID.customer, deserializedID.customer);
		assertEquals(originalID.bettingGroup, deserializedID.bettingGroup);
	}

	@Test
	void testEqualsAndHashCode() {
		CustomerBettingGroupID id1 = new CustomerBettingGroupID();
		id1.customer = 1L;
		id1.bettingGroup = 2L;

		CustomerBettingGroupID id2 = new CustomerBettingGroupID();
		id2.customer = 1L;
		id2.bettingGroup = 2L;

		CustomerBettingGroupID id3 = new CustomerBettingGroupID();
		id3.customer = 2L;
		id3.bettingGroup = 3L;

		assertEquals(id1, id2);
		assertNotEquals(id1, id3);

		assertEquals(id1.hashCode(), id2.hashCode());
		assertNotEquals(id1.hashCode(), id3.hashCode());
	}
}
