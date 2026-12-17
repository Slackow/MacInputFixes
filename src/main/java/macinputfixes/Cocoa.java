package macinputfixes;

import org.lwjgl.system.JNI;
import org.lwjgl.system.macosx.ObjCRuntime;

import static org.lwjgl.system.macosx.ObjCRuntime.objc_getClass;
import static org.lwjgl.system.macosx.ObjCRuntime.sel_registerName;

/** Read the two Cocoa clocks in seconds since boot using Minecraft's LWJGL. */
public final class Cocoa {
    private static final long SEND = ObjCRuntime.getLibrary().getFunctionAddress("objc_msgSend");
    private static final long PROCESS = JNI.invokePPP(objc_getClass("NSProcessInfo"), sel_registerName("processInfo"), SEND);
    private static final long APP = JNI.invokePPP(objc_getClass("NSApplication"), sel_registerName("sharedApplication"), SEND);
    private static final long UPTIME = sel_registerName("systemUptime");
    private static final long CURRENT_EVENT = sel_registerName("currentEvent");
    private static final long TIMESTAMP = sel_registerName("timestamp");

    private Cocoa() {}

    public static double uptime() {
        return JNI.invokePPD(PROCESS, UPTIME, SEND);
    }

    public static boolean eventPredates(double capture) {
        long event = JNI.invokePPP(APP, CURRENT_EVENT, SEND);
        if (event == 0) return false;
        double timestamp = JNI.invokePPD(event, TIMESTAMP, SEND);
        return timestamp > 0 && timestamp < capture;
    }
}
