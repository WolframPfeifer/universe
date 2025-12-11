package typecheck.topol;

import universe.qual.*;

@DSI
class EncTest {
    @Rep Object f;
    @Payload Object g;
    // :: error: (enc.dti.peer.field.forbidden)
    @Peer Object h;

    // it is necessary to write this explicitly at the moment
    @RepOnly EncTest() {}

    @RepOnly void m() {}

    // :: error: (enc.dti.reponly.method)
    void n() {}

    // static methods have no @RepOnly or @Payload restrictions
    static @Peer Object n2() {
        return new @Peer Object();
    }

    @RepOnly @Payload Object o(@Payload Object p1, @Payload Object p2) {
        return g;
    }

    // :: error: (enc.dti.payload.parameter)
    // :: error: (enc.dti.payload.parameter)
    // :: error: (enc.dti.payload.return)
    @RepOnly @Rep Object p(@Rep Object p1, @Peer Object p2) {
        @Rep Object r = new @Rep Object();
        return r;
    }
}
