package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    static final PorterDuff.Mode f35540k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f35541a;

    /* JADX INFO: renamed from: b */
    Object f35542b;

    /* JADX INFO: renamed from: c */
    public byte[] f35543c;

    /* JADX INFO: renamed from: d */
    public Parcelable f35544d;

    /* JADX INFO: renamed from: e */
    public int f35545e;

    /* JADX INFO: renamed from: f */
    public int f35546f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f35547g;

    /* JADX INFO: renamed from: h */
    PorterDuff.Mode f35548h;

    /* JADX INFO: renamed from: i */
    public String f35549i;

    /* JADX INFO: renamed from: j */
    public String f35550j;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api23Impl {
        /* JADX INFO: renamed from: a */
        static IconCompat m27239a(Object obj) {
            Preconditions.m27670h(obj);
            int iM27242d = m27242d(obj);
            if (iM27242d == 2) {
                return IconCompat.m27223l(null, m27241c(obj), m27240b(obj));
            }
            if (iM27242d == 4) {
                return IconCompat.m27220i(m27243e(obj));
            }
            if (iM27242d == 6) {
                return IconCompat.m27217f(m27243e(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f35542b = obj;
            return iconCompat;
        }

        /* JADX INFO: renamed from: b */
        static int m27240b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m27248a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e3) {
                Log.e("IconCompat", "Unable to get icon resource", e3);
                return 0;
            } catch (NoSuchMethodException e4) {
                Log.e("IconCompat", "Unable to get icon resource", e4);
                return 0;
            } catch (InvocationTargetException e5) {
                Log.e("IconCompat", "Unable to get icon resource", e5);
                return 0;
            }
        }

        /* JADX INFO: renamed from: c */
        static String m27241c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m27249b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e3) {
                Log.e("IconCompat", "Unable to get icon package", e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.e("IconCompat", "Unable to get icon package", e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.e("IconCompat", "Unable to get icon package", e5);
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        static int m27242d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m27250c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e3) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e3);
                return -1;
            } catch (NoSuchMethodException e4) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e4);
                return -1;
            } catch (InvocationTargetException e5) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e5);
                return -1;
            }
        }

        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: e */
        static Uri m27243e(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m27251d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e3) {
                Log.e("IconCompat", "Unable to get icon uri", e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.e("IconCompat", "Unable to get icon uri", e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.e("IconCompat", "Unable to get icon uri", e5);
                return null;
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static Drawable m27244f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static Icon m27245g(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f35541a) {
                case -1:
                    return (Icon) iconCompat.f35542b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f35542b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m27229o(), iconCompat.f35545e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f35542b, iconCompat.f35545e, iconCompat.f35546f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f35542b);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.m27216e((Bitmap) iconCompat.f35542b, false)) : Api26Impl.m27247b((Bitmap) iconCompat.f35542b);
                    break;
                case 6:
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 30) {
                        iconCreateWithBitmap = Api30Impl.m27252a(iconCompat.m27231r());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m27231r());
                        }
                        InputStream inputStreamM27232s = iconCompat.m27232s(context);
                        if (inputStreamM27232s == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m27231r());
                        }
                        if (i3 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.m27216e(BitmapFactory.decodeStream(inputStreamM27232s), false));
                        } else {
                            iconCreateWithBitmap = Api26Impl.m27247b(BitmapFactory.decodeStream(inputStreamM27232s));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f35547g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f35548h;
            if (mode != IconCompat.f35540k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Drawable m27246a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Icon m27247b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m27248a(Object obj) {
            return ((Icon) obj).getResId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static String m27249b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m27250c(Object obj) {
            return ((Icon) obj).getType();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static Uri m27251d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Icon m27252a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IconType {
    }

    @RestrictTo
    public IconCompat() {
        this.f35541a = -1;
        this.f35543c = null;
        this.f35544d = null;
        this.f35545e = 0;
        this.f35546f = 0;
        this.f35547g = null;
        this.f35548h = f35540k;
        this.f35549i = null;
    }

    IconCompat(int i3) {
        this.f35543c = null;
        this.f35544d = null;
        this.f35545e = 0;
        this.f35546f = 0;
        this.f35547g = null;
        this.f35548h = f35540k;
        this.f35549i = null;
        this.f35541a = i3;
    }

    /* JADX INFO: renamed from: A */
    private static String m27213A(int i3) {
        switch (i3) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: c */
    public static IconCompat m27214c(Icon icon) {
        return Api23Impl.m27239a(icon);
    }

    /* JADX INFO: renamed from: d */
    public static IconCompat m27215d(Icon icon) {
        if (Api23Impl.m27242d(icon) == 2 && Api23Impl.m27240b(icon) == 0) {
            return null;
        }
        return Api23Impl.m27239a(icon);
    }

    /* JADX INFO: renamed from: e */
    static Bitmap m27216e(Bitmap bitmap, boolean z2) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f3 = iMin;
        float f4 = 0.5f * f3;
        float f5 = 0.9166667f * f4;
        if (z2) {
            float f6 = 0.010416667f * f3;
            paint.setColor(0);
            paint.setShadowLayer(f6, 0.0f, f3 * 0.020833334f, 1023410176);
            canvas.drawCircle(f4, f4, f5, paint);
            paint.setShadowLayer(f6, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f4, f4, f5, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f4, f4, f5, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: f */
    public static IconCompat m27217f(Uri uri) {
        ObjectsCompat.m27656c(uri);
        return m27218g(uri.toString());
    }

    /* JADX INFO: renamed from: g */
    public static IconCompat m27218g(String str) {
        ObjectsCompat.m27656c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f35542b = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: h */
    public static IconCompat m27219h(Bitmap bitmap) {
        ObjectsCompat.m27656c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f35542b = bitmap;
        return iconCompat;
    }

    /* JADX INFO: renamed from: i */
    public static IconCompat m27220i(Uri uri) {
        ObjectsCompat.m27656c(uri);
        return m27221j(uri.toString());
    }

    /* JADX INFO: renamed from: j */
    public static IconCompat m27221j(String str) {
        ObjectsCompat.m27656c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f35542b = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: k */
    public static IconCompat m27222k(Context context, int i3) {
        ObjectsCompat.m27656c(context);
        return m27223l(context.getResources(), context.getPackageName(), i3);
    }

    /* JADX INFO: renamed from: l */
    public static IconCompat m27223l(Resources resources, String str, int i3) {
        ObjectsCompat.m27656c(str);
        if (i3 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f35545e = i3;
        if (resources != null) {
            try {
                iconCompat.f35542b = resources.getResourceName(i3);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f35542b = str;
        }
        iconCompat.f35550j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: p */
    static Resources m27224p(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, Segment.SIZE);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", str), e3);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: u */
    private Drawable m27225u(Context context) {
        switch (this.f35541a) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f35542b);
            case 2:
                String strM27229o = m27229o();
                if (TextUtils.isEmpty(strM27229o)) {
                    strM27229o = context.getPackageName();
                }
                try {
                    return ResourcesCompat.m27013f(m27224p(context, strM27229o), this.f35545e, context.getTheme());
                } catch (RuntimeException e3) {
                    Log.e("IconCompat", String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.f35545e), this.f35542b), e3);
                }
                break;
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f35542b, this.f35545e, this.f35546f));
            case 4:
                InputStream inputStreamM27232s = m27232s(context);
                if (inputStreamM27232s != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamM27232s));
                }
                return null;
            case 5:
                return new BitmapDrawable(context.getResources(), m27216e((Bitmap) this.f35542b, false));
            case 6:
                InputStream inputStreamM27232s2 = m27232s(context);
                if (inputStreamM27232s2 != null) {
                    return Build.VERSION.SDK_INT >= 26 ? Api26Impl.m27246a(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamM27232s2))) : new BitmapDrawable(context.getResources(), m27216e(BitmapFactory.decodeStream(inputStreamM27232s2), false));
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m27226b(Context context) {
        Object obj;
        if (this.f35541a != 2 || (obj = this.f35542b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            String str2 = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)[1];
            String str3 = str2.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1)[0];
            String str4 = str2.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1)[1];
            String str5 = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                return;
            }
            String strM27229o = m27229o();
            int identifier = m27224p(context, strM27229o).getIdentifier(str4, str3, str5);
            if (this.f35545e != identifier) {
                Log.i("IconCompat", "Id has changed for " + strM27229o + " " + str);
                this.f35545e = identifier;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public Bitmap m27227m() {
        int i3 = this.f35541a;
        if (i3 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f35542b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i3 == 1) {
            return (Bitmap) this.f35542b;
        }
        if (i3 == 5) {
            return m27216e((Bitmap) this.f35542b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    /* JADX INFO: renamed from: n */
    public int m27228n() {
        int i3 = this.f35541a;
        if (i3 == -1 && Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27240b(this.f35542b);
        }
        if (i3 == 2) {
            return this.f35545e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: o */
    public String m27229o() {
        int i3 = this.f35541a;
        if (i3 == -1 && Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27241c(this.f35542b);
        }
        if (i3 == 2) {
            String str = this.f35550j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f35542b).split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)[0] : this.f35550j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* JADX INFO: renamed from: q */
    public int m27230q() {
        int i3 = this.f35541a;
        return (i3 != -1 || Build.VERSION.SDK_INT < 23) ? i3 : Api23Impl.m27242d(this.f35542b);
    }

    /* JADX INFO: renamed from: r */
    public Uri m27231r() {
        int i3 = this.f35541a;
        if (i3 == -1 && Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27243e(this.f35542b);
        }
        if (i3 == 4 || i3 == 6) {
            return Uri.parse((String) this.f35542b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: s */
    public InputStream m27232s(Context context) {
        Uri uriM27231r = m27231r();
        String scheme = uriM27231r.getScheme();
        if ("content".equals(scheme) || C14170v8.h.f104164b.equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM27231r);
            } catch (Exception e3) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM27231r, e3);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f35542b));
        } catch (FileNotFoundException e4) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM27231r, e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public Drawable m27233t(Context context) {
        m27226b(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27244f(m27238z(context), context);
        }
        Drawable drawableM27225u = m27225u(context);
        if (drawableM27225u != null && (this.f35547g != null || this.f35548h != f35540k)) {
            drawableM27225u.mutate();
            DrawableCompat.m27196o(drawableM27225u, this.f35547g);
            DrawableCompat.m27197p(drawableM27225u, this.f35548h);
        }
        return drawableM27225u;
    }

    public String toString() {
        if (this.f35541a == -1) {
            return String.valueOf(this.f35542b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m27213A(this.f35541a));
        switch (this.f35541a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f35542b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f35542b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f35550j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m27228n())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f35545e);
                if (this.f35546f != 0) {
                    sb.append(" off=");
                    sb.append(this.f35546f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f35542b);
                break;
        }
        if (this.f35547g != null) {
            sb.append(" tint=");
            sb.append(this.f35547g);
        }
        if (this.f35548h != f35540k) {
            sb.append(" mode=");
            sb.append(this.f35548h);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    public void m27234v() {
        this.f35548h = PorterDuff.Mode.valueOf(this.f35549i);
        switch (this.f35541a) {
            case -1:
                Parcelable parcelable = this.f35544d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f35542b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f35544d;
                if (parcelable2 != null) {
                    this.f35542b = parcelable2;
                    return;
                }
                byte[] bArr = this.f35543c;
                this.f35542b = bArr;
                this.f35541a = 3;
                this.f35545e = 0;
                this.f35546f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f35543c, Charset.forName(C16907C.UTF16_NAME));
                this.f35542b = str;
                if (this.f35541a == 2 && this.f35550j == null) {
                    this.f35550j = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)[0];
                    return;
                }
                return;
            case 3:
                this.f35542b = this.f35543c;
                return;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m27235w(boolean z2) {
        this.f35549i = this.f35548h.name();
        switch (this.f35541a) {
            case -1:
                if (z2) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f35544d = (Parcelable) this.f35542b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z2) {
                    this.f35544d = (Parcelable) this.f35542b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f35542b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f35543c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f35543c = ((String) this.f35542b).getBytes(Charset.forName(C16907C.UTF16_NAME));
                return;
            case 3:
                this.f35543c = (byte[]) this.f35542b;
                return;
            case 4:
            case 6:
                this.f35543c = this.f35542b.toString().getBytes(Charset.forName(C16907C.UTF16_NAME));
                return;
        }
    }

    /* JADX INFO: renamed from: x */
    public Bundle m27236x() {
        Bundle bundle = new Bundle();
        switch (this.f35541a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f35542b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f35542b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f35542b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f35542b);
                break;
        }
        bundle.putInt("type", this.f35541a);
        bundle.putInt("int1", this.f35545e);
        bundle.putInt("int2", this.f35546f);
        bundle.putString("string1", this.f35550j);
        ColorStateList colorStateList = this.f35547g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f35548h;
        if (mode != f35540k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: y */
    public Icon m27237y() {
        return m27238z(null);
    }

    /* JADX INFO: renamed from: z */
    public Icon m27238z(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27245g(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }
}
