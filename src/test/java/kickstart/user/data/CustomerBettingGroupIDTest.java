package kickstart.user.data;

import org.junit.jupiter.api.Test;
import java.io.*;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class CustomerBettingGroupIDTest {

	@Test
	void testSerialization() throws IOException, ClassNotFoundException {
		CustomerBettingGroupID originalID = new CustomerBettingGroupID();
		setField(originalID, "customer", 1L);
		setField(originalID, "bettingGroup", 2L);

		ByteArrayOutputStream byteOutStream = new ByteArrayOutputStream();
		ObjectOutputStream outStream = new ObjectOutputStream(byteOutStream);
		outStream.writeObject(originalID);

		ByteArrayInputStream byteInStream = new ByteArrayInputStream(byteOutStream.toByteArray());
		ObjectInputStream inStream = new ObjectInputStream(byteInStream);
		CustomerBettingGroupID deserializedID = (CustomerBettingGroupID) inStream.readObject();

		assertEquals(getField(deserializedID, "customer"), 1L);
		assertEquals(getField(deserializedID, "bettingGroup"), 2L);
	}

	@Test
	void testEqualsAndHashCode() {
		CustomerBettingGroupID id1 = new CustomerBettingGroupID();
		setField(id1, "customer", 1L);
		setField(id1, "bettingGroup", 2L);

		CustomerBettingGroupID id2 = new CustomerBettingGroupID();
		setField(id2, "customer", 1L);
		setField(id2, "bettingGroup", 2L);

		CustomerBettingGroupID id3 = new CustomerBettingGroupID();
		setField(id3, "customer", 2L);
		setField(id3, "bettingGroup", 3L);

		assertTrue(areFieldsEqual(id1, id2));
		assertFalse(areFieldsEqual(id1, id3));
	}

	private void setField(Object object, String fieldName, Object value) {
		try {
			Field field = object.getClass().getDeclaredField(fieldName);
			field.setAccessible(true);
			field.set(object, value);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private Object getField(Object object, String fieldName) {
		try {
			Field field = object.getClass().getDeclaredField(fieldName);
			field.setAccessible(true);
			return field.get(object);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private boolean areFieldsEqual(CustomerBettingGroupID id1, CustomerBettingGroupID id2) {
		try {
			Field customerField = id1.getClass().getDeclaredField("customer");
			Field bettingGroupField = id1.getClass().getDeclaredField("bettingGroup");
			customerField.setAccessible(true);
			bettingGroupField.setAccessible(true);
			return customerField.get(id1).equals(customerField.get(id2)) &&
				bettingGroupField.get(id1).equals(bettingGroupField.get(id2));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
