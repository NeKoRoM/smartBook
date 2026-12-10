package com.apm.insight.p022b;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.apm.insight.C3915c;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.b.k */
/* JADX INFO: loaded from: classes2.dex */
public class C3913k {

    /* JADX INFO: renamed from: a */
    private static MessageQueue f52013a;

    /* JADX INFO: renamed from: b */
    private static Field f52014b;

    /* JADX INFO: renamed from: c */
    private static Field f52015c;

    /* JADX INFO: renamed from: a */
    protected static Message m44523a(Message message) {
        Field field = f52015c;
        if (field != null) {
            try {
                return (Message) field.get(message);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = Class.forName("android.os.Message").getDeclaredField("next");
            f52015c = declaredField;
            declaredField.setAccessible(true);
            return (Message) f52015c.get(message);
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Message m44524a(MessageQueue messageQueue) {
        Field field = f52014b;
        if (field != null) {
            try {
                return (Message) field.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
            f52014b = declaredField;
            declaredField.setAccessible(true);
            return (Message) f52014b.get(messageQueue);
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static MessageQueue m44525a() {
        MessageQueue queue;
        if (f52013a == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                queue = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                queue = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    f52013a = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            f52013a = queue;
        }
        return f52013a;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m44526a(int i3, long j3) {
        MessageQueue messageQueueM44525a = m44525a();
        JSONArray jSONArray = new JSONArray();
        if (messageQueueM44525a == null) {
            return jSONArray;
        }
        try {
            synchronized (messageQueueM44525a) {
                try {
                    Message messageM44524a = m44524a(messageQueueM44525a);
                    if (messageM44524a == null) {
                        return jSONArray;
                    }
                    int i4 = 0;
                    int i5 = 0;
                    while (messageM44524a != null && i4 < i3) {
                        i4++;
                        i5++;
                        JSONObject jSONObjectM44527a = m44527a(messageM44524a, j3);
                        try {
                            jSONObjectM44527a.put("id", i5);
                        } catch (JSONException unused) {
                        }
                        jSONArray.put(jSONObjectM44527a);
                        messageM44524a = m44523a(messageM44524a);
                    }
                    return jSONArray;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th2);
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m44527a(Message message, long j3) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j3);
            if (message.getCallback() != null) {
                jSONObject.put("callback", String.valueOf(message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", String.valueOf(message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            Object obj = message.obj;
            if (obj != null) {
                jSONObject.put("obj", obj);
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }
}
