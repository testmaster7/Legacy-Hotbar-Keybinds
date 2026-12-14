package dev.testmaster7.hotbar;
public final class LabelsTest {
    public static void main(String[] args) throws Exception {
        VisibilityTest.verify();
        assert Labels.shortName("key.keyboard.q","q").equals("Q");
        assert Labels.shortName("key.keyboard.caps.lock","Caps Lock").equals("Cap");
        assert Labels.shortName("key.mouse.4","Button 4").equals("M4");
        assert Labels.shortName("key.keyboard.1","1").equals("1");
        assert Labels.shortName("key.keyboard.left.shift","Left Shift").equals("LS");
        assert Labels.shortName("key.keyboard.f12","F12").equals("F12");
        assert Labels.shortName("key.keyboard.unknown","Unknown").isEmpty();
        for (int i=0;i<46;i++) {
            assert Labels.index(i,false)==(i<9?i:-1);
            assert Labels.index(i,true)==(i>=36 && i<=44?i-36:-1);
        }
    }
}
