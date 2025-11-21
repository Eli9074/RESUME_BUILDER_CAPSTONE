@Test
public void testResumeSettersAndGetters() {
    Resume r = new Resume();

    r.setFullName("TestName");
    assertEquals("TestName", r.getFullName());
}
