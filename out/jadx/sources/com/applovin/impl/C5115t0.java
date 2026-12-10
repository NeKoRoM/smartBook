package com.applovin.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: renamed from: com.applovin.impl.t0 */
/* JADX INFO: loaded from: classes.dex */
public class C5115t0 {

    /* JADX INFO: renamed from: e */
    private static C5115t0 f59142e;

    /* JADX INFO: renamed from: f */
    private static final Object f59143f = new Object();

    /* JADX INFO: renamed from: a */
    private final Bundle f59144a;

    /* JADX INFO: renamed from: b */
    private final int f59145b;

    /* JADX INFO: renamed from: c */
    private final boolean f59146c;

    /* JADX INFO: renamed from: d */
    private final String f59147d;

    private C5115t0(Context context) throws Throwable {
        Bundle bundle;
        int iIntValue;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            bundle = applicationInfo.metaData;
            try {
                try {
                    String str = applicationInfo.processName;
                    this.f59144a = bundle;
                    this.f59147d = str;
                } catch (PackageManager.NameNotFoundException e3) {
                    e = e3;
                    C5030n.m52220c("AndroidManifest", "Failed to get meta data.", e);
                    this.f59144a = bundle;
                    this.f59147d = null;
                }
            } catch (Throwable th) {
                th = th;
                this.f59144a = bundle;
                this.f59147d = null;
                throw th;
            }
        } catch (PackageManager.NameNotFoundException e4) {
            e = e4;
            bundle = null;
        } catch (Throwable th2) {
            th = th2;
            bundle = null;
            this.f59144a = bundle;
            this.f59147d = null;
            throw th;
        }
        boolean z2 = false;
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
            int eventType = xmlResourceParserOpenXmlResourceParser.getEventType();
            iIntValue = 0;
            boolean zBooleanValue = false;
            do {
                if (2 == eventType) {
                    try {
                        if (xmlResourceParserOpenXmlResourceParser.getName().equals("application")) {
                            for (int i3 = 0; i3 < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i3++) {
                                String attributeName = xmlResourceParserOpenXmlResourceParser.getAttributeName(i3);
                                String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(i3);
                                if (attributeName.equals("networkSecurityConfig")) {
                                    iIntValue = Integer.valueOf(attributeValue.substring(1)).intValue();
                                } else if (attributeName.equals("usesCleartextTraffic")) {
                                    zBooleanValue = Boolean.valueOf(attributeValue).booleanValue();
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = zBooleanValue;
                        try {
                            C5030n.m52220c("AndroidManifest", "Failed to parse AndroidManifest.xml.", th);
                            return;
                        } finally {
                            this.f59145b = iIntValue;
                            this.f59146c = z2;
                        }
                    }
                }
                eventType = xmlResourceParserOpenXmlResourceParser.next();
            } while (eventType != 1);
            this.f59145b = iIntValue;
            this.f59146c = zBooleanValue;
        } catch (Throwable th4) {
            th = th4;
            iIntValue = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5115t0 m52541a(Context context) {
        C5115t0 c5115t0;
        synchronized (f59143f) {
            try {
                if (f59142e == null) {
                    f59142e = new C5115t0(context);
                }
                c5115t0 = f59142e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5115t0;
    }

    /* JADX INFO: renamed from: a */
    public String m52542a() {
        return this.f59147d;
    }

    /* JADX INFO: renamed from: a */
    public String m52543a(String str, String str2) {
        Bundle bundle = this.f59144a;
        return bundle != null ? bundle.getString(str, str2) : str2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m52544a(String str) {
        Bundle bundle = this.f59144a;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m52545a(String str, boolean z2) {
        Bundle bundle = this.f59144a;
        return bundle != null ? bundle.getBoolean(str, z2) : z2;
    }
}
