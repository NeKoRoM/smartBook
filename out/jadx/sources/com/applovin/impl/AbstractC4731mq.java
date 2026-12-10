package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5055d;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.mq */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4731mq {

    /* JADX INFO: renamed from: a */
    private static final DateFormat f56812a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);

    /* JADX INFO: renamed from: b */
    private static final Random f56813b = new Random(System.currentTimeMillis());

    /* JADX INFO: renamed from: a */
    public static Uri m50164a(String str, long j3, Uri uri, EnumC4372fq enumC4372fq, C5018j c5018j) {
        if (!URLUtil.isValidUrl(str)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("VastUtils", "Unable to replace macros in invalid URL string.");
            }
            return null;
        }
        try {
            String string = Integer.toString(enumC4372fq.m48122b());
            String strReplace = str.replace("[ERRORCODE]", string).replace("[REASON]", string);
            if (j3 >= 0) {
                strReplace = strReplace.replace("[CONTENTPLAYHEAD]", m50166a(j3));
            }
            if (uri != null) {
                strReplace = strReplace.replace("[ASSETURI]", uri.toString());
            }
            return Uri.parse(strReplace.replace("[CACHEBUSTING]", m50165a()).replace("[TIMESTAMP]", m50179b()));
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("VastUtils", "Unable to replace macros in URL string " + str, th);
            }
            c5018j.m51997D().m49519a("VastUtils", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m50165a() {
        return Integer.toString(f56813b.nextInt(89999999) + 10000000);
    }

    /* JADX INFO: renamed from: a */
    private static String m50166a(long j3) {
        if (j3 <= 0) {
            return "00:00:00.000";
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(j3);
        long minutes = timeUnit.toMinutes(j3);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        return String.format(Locale.US, "%02d:%02d:%02d.000", Long.valueOf(hours), Long.valueOf(minutes % timeUnit2.toSeconds(1L)), Long.valueOf(j3 % timeUnit2.toSeconds(1L)));
    }

    /* JADX INFO: renamed from: a */
    public static String m50167a(AbstractC4335eq abstractC4335eq) {
        C4337es c4337esM47705b;
        if (abstractC4335eq == null) {
            throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
        }
        List listM47687a = abstractC4335eq.m47687a();
        int size = abstractC4335eq.m47687a().size();
        if (size <= 0 || (c4337esM47705b = ((C4337es) listM47687a.get(size - 1)).m47705b("VASTAdTagURI")) == null) {
            return null;
        }
        return c4337esM47705b.m47709d();
    }

    /* JADX INFO: renamed from: a */
    public static String m50168a(C4337es c4337es, String str, String str2) {
        C4337es c4337esM47707c = c4337es.m47707c(str);
        if (c4337esM47707c != null) {
            String strM47709d = c4337esM47707c.m47709d();
            if (StringUtils.isValidString(strM47709d)) {
                return strM47709d;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    private static Set m50169a(AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        if (abstractC4335eq == null) {
            return null;
        }
        List<C4337es> listM47687a = abstractC4335eq.m47687a();
        Set hashSet = new HashSet(listM47687a.size());
        for (C4337es c4337es : listM47687a) {
            C4337es c4337esM47705b = c4337es.m47705b("Wrapper");
            if (c4337esM47705b == null) {
                c4337esM47705b = c4337es.m47705b("InLine");
            }
            hashSet = c4337esM47705b != null ? m50170a(hashSet, c4337esM47705b.m47703a("Error"), abstractC4335eq, c5018j) : m50170a(hashSet, c4337es.m47703a("Error"), abstractC4335eq, c5018j);
        }
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("VastUtils", "Retrieved " + hashSet.size() + " top level error trackers: " + hashSet);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    private static Set m50170a(Set set, List list, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4556kq c4556kqM49330a = C4556kq.m49330a((C4337es) it.next(), abstractC4335eq, c5018j);
                if (c4556kqM49330a != null) {
                    set.add(c4556kqM49330a);
                }
            }
        }
        return set;
    }

    /* JADX INFO: renamed from: a */
    public static void m50171a(AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, EnumC4372fq enumC4372fq, int i3, C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
        }
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(i3);
        }
        m50175a(m50169a(abstractC4335eq, c5018j), enumC4372fq, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static void m50172a(C4337es c4337es, Map map, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        List<C4337es> listM47703a;
        if (c5018j == null) {
            throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        }
        if (c4337es == null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("VastUtils", "Unable to render event trackers; null node provided");
                return;
            }
            return;
        }
        if (map == null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("VastUtils", "Unable to render event trackers; null event trackers provided");
                return;
            }
            return;
        }
        C4337es c4337esM47707c = c4337es.m47707c("TrackingEvents");
        if (c4337esM47707c == null || (listM47703a = c4337esM47707c.m47703a("Tracking")) == null) {
            return;
        }
        for (C4337es c4337es2 : listM47703a) {
            String str = (String) c4337es2.m47704a().get(NotificationCompat.CATEGORY_EVENT);
            if (StringUtils.isValidString(str)) {
                C4556kq c4556kqM49330a = C4556kq.m49330a(c4337es2, abstractC4335eq, c5018j);
                if (c4556kqM49330a != null) {
                    Set set = (Set) map.get(str);
                    if (set != null) {
                        set.add(c4556kqM49330a);
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(c4556kqM49330a);
                        map.put(str, hashSet);
                    }
                }
            } else {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52230b("VastUtils", "Could not find event for tracking node = " + c4337es2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m50173a(List list, Set set, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        }
        if (list == null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("VastUtils", "Unable to render trackers; null nodes provided");
                return;
            }
            return;
        }
        if (set == null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("VastUtils", "Unable to render trackers; null trackers provided");
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4556kq c4556kqM49330a = C4556kq.m49330a((C4337es) it.next(), abstractC4335eq, c5018j);
            if (c4556kqM49330a != null) {
                set.add(c4556kqM49330a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m50174a(Set set, long j3, Uri uri, EnumC4372fq enumC4372fq, C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        }
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Uri uriM50164a = m50164a(((C4556kq) it.next()).m49334c(), j3, uri, enumC4372fq, c5018j);
            if (uriM50164a != null) {
                c5018j.m52023W().m52318a(C5055d.m52325b().m52365d(uriM50164a.toString()).m52357a(false).m52358a(), false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m50175a(Set set, EnumC4372fq enumC4372fq, C5018j c5018j) {
        m50174a(set, -1L, (Uri) null, enumC4372fq, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static void m50176a(Set set, C5018j c5018j) {
        m50174a(set, -1L, (Uri) null, EnumC4372fq.UNSPECIFIED, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50177a(C4186aq c4186aq) {
        C4298dq c4298dqM46264l1;
        C4483iq c4483iqM47391e;
        if (c4186aq == null || (c4298dqM46264l1 = c4186aq.m46264l1()) == null || (c4483iqM47391e = c4298dqM46264l1.m47391e()) == null) {
            return false;
        }
        return c4483iqM47391e.m48872c() != null || StringUtils.isValidString(c4483iqM47391e.m48871b());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50178a(C4337es c4337es) {
        if (c4337es != null) {
            return c4337es.m47705b("InLine") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    /* JADX INFO: renamed from: b */
    private static String m50179b() {
        DateFormat dateFormat = f56812a;
        dateFormat.setTimeZone(TimeZone.getDefault());
        return dateFormat.format(new Date());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m50180b(C4186aq c4186aq) {
        C4768nq c4768nqM46272v1;
        List listM50330g;
        return (c4186aq == null || (c4768nqM46272v1 = c4186aq.m46272v1()) == null || (listM50330g = c4768nqM46272v1.m50330g()) == null || listM50330g.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m50181b(C4337es c4337es) {
        if (c4337es != null) {
            return c4337es.m47705b("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    /* JADX INFO: renamed from: c */
    public static EnumC4372fq m50182c(C4186aq c4186aq) {
        if (m50180b(c4186aq) || m50177a(c4186aq)) {
            return null;
        }
        return EnumC4372fq.GENERAL_WRAPPER_ERROR;
    }
}
