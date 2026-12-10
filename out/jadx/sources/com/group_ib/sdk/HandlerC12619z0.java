package com.group_ib.sdk;

import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Message;
import android.view.Display;
import com.json.C14170v8;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.z0 */
/* JADX INFO: loaded from: classes12.dex */
public final class HandlerC12619z0 extends HandlerC12549i1 {

    /* JADX INFO: renamed from: h */
    public static final String f94514h = C12508a0.m88981b(7);

    /* JADX INFO: renamed from: i */
    public static final String f94515i = C12508a0.m88981b(8);

    /* JADX INFO: renamed from: j */
    public static final String f94516j = C12508a0.m88981b(9);

    /* JADX INFO: renamed from: k */
    public static final String f94517k = C12508a0.m88981b(12);

    /* JADX INFO: renamed from: l */
    public static final String f94518l = C12508a0.m88981b(13);

    /* JADX INFO: renamed from: m */
    public static final String f94519m = C12508a0.m88981b(15);

    /* JADX INFO: renamed from: n */
    public static final String f94520n = C12508a0.m88981b(16);

    /* JADX INFO: renamed from: o */
    public static final String f94521o = C12508a0.m88981b(17);

    /* JADX INFO: renamed from: p */
    public static final String f94522p = C12508a0.m88981b(18);

    /* JADX INFO: renamed from: c */
    public a f94523c;

    /* JADX INFO: renamed from: d */
    public DisplayManager f94524d;

    /* JADX INFO: renamed from: f */
    public final HashMap f94525f;

    /* JADX INFO: renamed from: g */
    public JSONArray f94526g;

    /* JADX INFO: renamed from: com.group_ib.sdk.z0$a */
    /* JADX INFO: loaded from: classes9.dex */
    public class a implements DisplayManager.DisplayListener {
        public a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i3) {
            HandlerC12619z0.this.m89197b(true, b.m89198a(HandlerC12619z0.this.f94524d.getDisplay(i3)));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i3) {
            Display display = HandlerC12619z0.this.f94524d.getDisplay(i3);
            if (display == null || display.getState() != 1) {
                return;
            }
            HandlerC12619z0 handlerC12619z0 = HandlerC12619z0.this;
            handlerC12619z0.m89197b(false, (b) handlerC12619z0.f94525f.get(Integer.valueOf(i3)));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i3) {
            HandlerC12619z0 handlerC12619z0 = HandlerC12619z0.this;
            handlerC12619z0.m89197b(false, (b) handlerC12619z0.f94525f.get(Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.z0$b */
    /* JADX INFO: loaded from: classes.dex */
    public static class b {

        /* JADX INFO: renamed from: e */
        public static final HashMap f94528e;

        /* JADX INFO: renamed from: a */
        public final int f94529a;

        /* JADX INFO: renamed from: b */
        public final String f94530b;

        /* JADX INFO: renamed from: c */
        public final String f94531c;

        /* JADX INFO: renamed from: d */
        public final int f94532d;

        static {
            HashMap map = new HashMap();
            f94528e = map;
            int i3 = Build.VERSION.SDK_INT;
            map.put(1, "supports protected buffers");
            map.put(2, "secure");
            map.put(4, "private");
            map.put(8, "presentation");
            if (i3 >= 23) {
                map.put(16, "round");
            }
        }

        public b(int i3, String str, String str2, int i4) {
            this.f94529a = i3;
            this.f94530b = str;
            this.f94531c = str2;
            this.f94532d = i4;
        }

        /* JADX INFO: renamed from: a */
        public static b m89198a(Display display) {
            if (display == null || display.getDisplayId() == 0 || display.getState() != 2) {
                return null;
            }
            String strReplace = null;
            String string = null;
            String strReplace2 = null;
            for (String str : display.toString().split(", ")) {
                if (str.startsWith("uniqueId ")) {
                    strReplace2 = str.replace("uniqueId ", "").replace("\"", "");
                } else if (str.startsWith("type ")) {
                    strReplace = str.replace("type ", "");
                } else if (str.startsWith(HandlerC12619z0.f94522p)) {
                    String[] strArrSplit = str.split(" ");
                    if (strArrSplit.length > 1) {
                        string = strArrSplit[1];
                    }
                }
            }
            if (strReplace == null) {
                try {
                    Object objInvoke = display.getClass().getDeclaredMethod(HandlerC12619z0.f94517k, null).invoke(display, null);
                    if (objInvoke instanceof Integer) {
                        strReplace = ((Integer) objInvoke).intValue() == display.getClass().getDeclaredField(HandlerC12619z0.f94520n).getInt(null) ? "virtual" : "";
                    }
                } catch (Exception e3) {
                    C12572n1.m89092f(HandlerC12619z0.f94514h, "failed to invoke method " + HandlerC12619z0.f94517k, e3);
                }
            }
            if (strReplace != null && !strReplace.equalsIgnoreCase("virtual")) {
                return null;
            }
            if (string == null) {
                try {
                    Object objInvoke2 = display.getClass().getDeclaredMethod(HandlerC12619z0.f94518l, null).invoke(display, null);
                    if (objInvoke2 != null) {
                        string = objInvoke2.toString();
                    }
                } catch (Exception e4) {
                    C12572n1.m89092f(HandlerC12619z0.f94514h, "failed to invoke method " + HandlerC12619z0.f94518l, e4);
                }
            }
            return new b(display.getDisplayId(), strReplace2, string, display.getFlags());
        }

        /* JADX INFO: renamed from: b */
        public final JSONObject m89199b() {
            JSONArray jSONArray;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f94529a).put("uid", this.f94530b).put(HandlerC12619z0.f94519m, this.f94531c);
                if (this.f94532d > 0) {
                    jSONArray = new JSONArray();
                    int i3 = this.f94532d;
                    int i4 = 0;
                    while (i3 != 0) {
                        if ((i3 & 1) != 0) {
                            int i5 = 1 << i4;
                            Object objValueOf = (String) f94528e.get(Integer.valueOf(i5));
                            if (objValueOf == null) {
                                objValueOf = Integer.valueOf(i5);
                            }
                            jSONArray.put(objValueOf);
                        }
                        i3 >>= 1;
                        i4++;
                    }
                } else {
                    jSONArray = null;
                }
                jSONObject.put("flags", jSONArray);
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public HandlerC12619z0(MobileSdkService mobileSdkService) {
        super(mobileSdkService);
        this.f94523c = null;
        this.f94524d = null;
        this.f94525f = new HashMap();
        this.f94526g = null;
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        if (this.f94524d != null) {
            this.f94525f.clear();
            a aVar = this.f94523c;
            if (aVar instanceof DisplayManager.DisplayListener) {
                this.f94524d.unregisterDisplayListener(aVar);
                this.f94523c = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m89197b(boolean z2, b bVar) {
        if (bVar == null) {
            return;
        }
        HashMap map = this.f94525f;
        Integer numValueOf = Integer.valueOf(bVar.f94529a);
        if (z2) {
            map.put(numValueOf, bVar);
        } else {
            map.remove(numValueOf);
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("t", System.currentTimeMillis()).put("state", z2 ? f94515i : f94516j).put(f94521o, bVar.m89199b());
            if (this.f94526g == null) {
                this.f94526g = new JSONArray();
            }
            this.f94526g.put(jSONObjectPut);
            C12572n1.m89091e(f94514h, jSONObjectPut.toString());
            sendEmptyMessageDelayed(1024, 1000L);
        } catch (Exception e3) {
            C12572n1.m89095i(f94514h, "failed to get event data", e3);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.what != 1024) {
            return;
        }
        removeMessages(1024);
        JSONArray jSONArray = this.f94526g;
        if (jSONArray != null) {
            MobileSdkService mobileSdkService = this.f94289b;
            synchronized (mobileSdkService.f94154p) {
                mobileSdkService.f94139M = jSONArray;
                mobileSdkService.f94155q.m88978b(true);
            }
            this.f94526g = null;
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        if (this.f94523c == null) {
            DisplayManager displayManager = (DisplayManager) this.f94289b.getSystemService(C14170v8.h.f104168d);
            this.f94524d = displayManager;
            if (displayManager != null) {
                Display[] displays = displayManager.getDisplays();
                if (displays != null) {
                    for (Display display : displays) {
                        m89197b(true, b.m89198a(display));
                    }
                }
                a aVar = new a();
                this.f94524d.registerDisplayListener(aVar, this);
                this.f94523c = aVar;
            }
        }
    }
}
