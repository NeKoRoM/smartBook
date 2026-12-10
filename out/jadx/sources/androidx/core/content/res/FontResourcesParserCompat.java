package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import androidx.core.provider.FontRequest;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public class FontResourcesParserCompat {

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26989a(TypedArray typedArray, int i3) {
            return typedArray.getType(i3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface FamilyResourceEntry {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class FontFamilyFilesResourceEntry implements FamilyResourceEntry {

        /* JADX INFO: renamed from: a */
        private final FontFileResourceEntry[] f35409a;

        public FontFamilyFilesResourceEntry(FontFileResourceEntry[] fontFileResourceEntryArr) {
            this.f35409a = fontFileResourceEntryArr;
        }

        /* JADX INFO: renamed from: a */
        public FontFileResourceEntry[] m26990a() {
            return this.f35409a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class FontFileResourceEntry {

        /* JADX INFO: renamed from: a */
        private final String f35410a;

        /* JADX INFO: renamed from: b */
        private final int f35411b;

        /* JADX INFO: renamed from: c */
        private final boolean f35412c;

        /* JADX INFO: renamed from: d */
        private final String f35413d;

        /* JADX INFO: renamed from: e */
        private final int f35414e;

        /* JADX INFO: renamed from: f */
        private final int f35415f;

        public FontFileResourceEntry(String str, int i3, boolean z2, String str2, int i4, int i5) {
            this.f35410a = str;
            this.f35411b = i3;
            this.f35412c = z2;
            this.f35413d = str2;
            this.f35414e = i4;
            this.f35415f = i5;
        }

        /* JADX INFO: renamed from: a */
        public String m26991a() {
            return this.f35410a;
        }

        /* JADX INFO: renamed from: b */
        public int m26992b() {
            return this.f35415f;
        }

        /* JADX INFO: renamed from: c */
        public int m26993c() {
            return this.f35414e;
        }

        /* JADX INFO: renamed from: d */
        public String m26994d() {
            return this.f35413d;
        }

        /* JADX INFO: renamed from: e */
        public int m26995e() {
            return this.f35411b;
        }

        /* JADX INFO: renamed from: f */
        public boolean m26996f() {
            return this.f35412c;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ProviderResourceEntry implements FamilyResourceEntry {

        /* JADX INFO: renamed from: a */
        private final FontRequest f35416a;

        /* JADX INFO: renamed from: b */
        private final int f35417b;

        /* JADX INFO: renamed from: c */
        private final int f35418c;

        /* JADX INFO: renamed from: d */
        private final String f35419d;

        public ProviderResourceEntry(FontRequest fontRequest, int i3, int i4, String str) {
            this.f35416a = fontRequest;
            this.f35418c = i3;
            this.f35417b = i4;
            this.f35419d = str;
        }

        /* JADX INFO: renamed from: a */
        public int m26997a() {
            return this.f35418c;
        }

        /* JADX INFO: renamed from: b */
        public FontRequest m26998b() {
            return this.f35416a;
        }

        /* JADX INFO: renamed from: c */
        public String m26999c() {
            return this.f35419d;
        }

        /* JADX INFO: renamed from: d */
        public int m27000d() {
            return this.f35417b;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m26981a(TypedArray typedArray, int i3) {
        return Api21Impl.m26989a(typedArray, i3);
    }

    /* JADX INFO: renamed from: b */
    public static FamilyResourceEntry m26982b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m26984d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: c */
    public static List m26983c(Resources resources, int i3) {
        if (i3 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i3);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m26981a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i4 = 0; i4 < typedArrayObtainTypedArray.length(); i4++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i4, 0);
                    if (resourceId != 0) {
                        arrayList.add(m26988h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m26988h(resources.getStringArray(i3)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    private static FamilyResourceEntry m26984d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m26985e(xmlPullParser, resources);
        }
        m26987g(xmlPullParser);
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static FamilyResourceEntry m26985e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f35068h);
        String string = typedArrayObtainAttributes.getString(R.styleable.f35069i);
        String string2 = typedArrayObtainAttributes.getString(R.styleable.f35073m);
        String string3 = typedArrayObtainAttributes.getString(R.styleable.f35074n);
        int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.f35070j, 0);
        int integer = typedArrayObtainAttributes.getInteger(R.styleable.f35071k, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(R.styleable.f35072l, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        String string4 = typedArrayObtainAttributes.getString(R.styleable.f35075o);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m26987g(xmlPullParser);
            }
            return new ProviderResourceEntry(new FontRequest(string, string2, string3, m26983c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m26986f(xmlPullParser, resources));
                } else {
                    m26987g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new FontFamilyFilesResourceEntry((FontFileResourceEntry[]) arrayList.toArray(new FontFileResourceEntry[0]));
    }

    /* JADX INFO: renamed from: f */
    private static FontFileResourceEntry m26986f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f35076p);
        int i3 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(R.styleable.f35085y) ? R.styleable.f35085y : R.styleable.f35078r, CommonGatewayClient.CODE_400);
        boolean z2 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(R.styleable.f35083w) ? R.styleable.f35083w : R.styleable.f35079s, 0);
        int i4 = typedArrayObtainAttributes.hasValue(R.styleable.f35086z) ? R.styleable.f35086z : R.styleable.f35080t;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(R.styleable.f35084x) ? R.styleable.f35084x : R.styleable.f35081u);
        int i5 = typedArrayObtainAttributes.getInt(i4, 0);
        int i6 = typedArrayObtainAttributes.hasValue(R.styleable.f35082v) ? R.styleable.f35082v : R.styleable.f35077q;
        int resourceId = typedArrayObtainAttributes.getResourceId(i6, 0);
        String string2 = typedArrayObtainAttributes.getString(i6);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m26987g(xmlPullParser);
        }
        return new FontFileResourceEntry(string2, i3, z2, string, i5, resourceId);
    }

    /* JADX INFO: renamed from: g */
    private static void m26987g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i3 = 1;
        while (i3 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i3++;
            } else if (next == 3) {
                i3--;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static List m26988h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
