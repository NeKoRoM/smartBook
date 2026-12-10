package androidx.core.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes11.dex */
public final class ContentInfoCompat {

    /* JADX INFO: renamed from: a */
    private final Compat f35912a;

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static final class Api31Impl {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static Pair<ContentInfo, ContentInfo> m27709a(@NonNull ContentInfo contentInfo, @NonNull final Predicate<ClipData.Item> predicate) {
            ClipData clip = contentInfo.getClip();
            if (clip.getItemCount() == 1) {
                boolean zTest = predicate.test(clip.getItemAt(0));
                ContentInfo contentInfo2 = zTest ? contentInfo : null;
                if (zTest) {
                    contentInfo = null;
                }
                return Pair.create(contentInfo2, contentInfo);
            }
            Objects.requireNonNull(predicate);
            Pair pairM27702f = ContentInfoCompat.m27702f(clip, new androidx.core.util.Predicate() { // from class: androidx.core.view.b
                @Override // androidx.core.util.Predicate
                public final boolean test(Object obj) {
                    return predicate.test((ClipData.Item) obj);
                }
            });
            if (pairM27702f.first == null) {
                return Pair.create(null, contentInfo);
            }
            return pairM27702f.second == null ? Pair.create(contentInfo, null) : Pair.create(new ContentInfo.Builder(contentInfo).setClip((ClipData) pairM27702f.first).build(), new ContentInfo.Builder(contentInfo).setClip((ClipData) pairM27702f.second).build());
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final BuilderCompat f35913a;

        public Builder(ClipData clipData, int i3) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f35913a = new BuilderCompat31Impl(clipData, i3);
            } else {
                this.f35913a = new BuilderCompatImpl(clipData, i3);
            }
        }

        /* JADX INFO: renamed from: a */
        public ContentInfoCompat m27710a() {
            return this.f35913a.build();
        }

        /* JADX INFO: renamed from: b */
        public Builder m27711b(Bundle bundle) {
            this.f35913a.setExtras(bundle);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m27712c(int i3) {
            this.f35913a.setFlags(i3);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m27713d(Uri uri) {
            this.f35913a.mo27714a(uri);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private interface BuilderCompat {
        /* JADX INFO: renamed from: a */
        void mo27714a(Uri uri);

        ContentInfoCompat build();

        void setExtras(Bundle bundle);

        void setFlags(int i3);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class BuilderCompat31Impl implements BuilderCompat {

        /* JADX INFO: renamed from: a */
        private final ContentInfo.Builder f35914a;

        BuilderCompat31Impl(ClipData clipData, int i3) {
            this.f35914a = AbstractC2093e.m28535a(clipData, i3);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        /* JADX INFO: renamed from: a */
        public void mo27714a(Uri uri) {
            this.f35914a.setLinkUri(uri);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new Compat31Impl(this.f35914a.build()));
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setExtras(Bundle bundle) {
            this.f35914a.setExtras(bundle);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setFlags(int i3) {
            this.f35914a.setFlags(i3);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class BuilderCompatImpl implements BuilderCompat {

        /* JADX INFO: renamed from: a */
        ClipData f35915a;

        /* JADX INFO: renamed from: b */
        int f35916b;

        /* JADX INFO: renamed from: c */
        int f35917c;

        /* JADX INFO: renamed from: d */
        Uri f35918d;

        /* JADX INFO: renamed from: e */
        Bundle f35919e;

        BuilderCompatImpl(ClipData clipData, int i3) {
            this.f35915a = clipData;
            this.f35916b = i3;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        /* JADX INFO: renamed from: a */
        public void mo27714a(Uri uri) {
            this.f35918d = uri;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new CompatImpl(this));
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setExtras(Bundle bundle) {
            this.f35919e = bundle;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setFlags(int i3) {
            this.f35917c = i3;
        }
    }

    private interface Compat {
        /* JADX INFO: renamed from: b */
        ClipData mo27715b();

        /* JADX INFO: renamed from: f */
        int mo27716f();

        /* JADX INFO: renamed from: g */
        ContentInfo mo27717g();

        int getFlags();
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Compat31Impl implements Compat {

        /* JADX INFO: renamed from: a */
        private final ContentInfo f35920a;

        Compat31Impl(ContentInfo contentInfo) {
            this.f35920a = AbstractC2045a.m28281a(Preconditions.m27670h(contentInfo));
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        /* JADX INFO: renamed from: b */
        public ClipData mo27715b() {
            return this.f35920a.getClip();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        /* JADX INFO: renamed from: f */
        public int mo27716f() {
            return this.f35920a.getSource();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        /* JADX INFO: renamed from: g */
        public ContentInfo mo27717g() {
            return this.f35920a;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getFlags() {
            return this.f35920a.getFlags();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f35920a + "}";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class CompatImpl implements Compat {

        /* JADX INFO: renamed from: a */
        private final ClipData f35921a;

        /* JADX INFO: renamed from: b */
        private final int f35922b;

        /* JADX INFO: renamed from: c */
        private final int f35923c;

        /* JADX INFO: renamed from: d */
        private final Uri f35924d;

        /* JADX INFO: renamed from: e */
        private final Bundle f35925e;

        CompatImpl(BuilderCompatImpl builderCompatImpl) {
            this.f35921a = (ClipData) Preconditions.m27670h(builderCompatImpl.f35915a);
            this.f35922b = Preconditions.m27666d(builderCompatImpl.f35916b, 0, 5, "source");
            this.f35923c = Preconditions.m27669g(builderCompatImpl.f35917c, 1);
            this.f35924d = builderCompatImpl.f35918d;
            this.f35925e = builderCompatImpl.f35919e;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        /* JADX INFO: renamed from: b */
        public ClipData mo27715b() {
            return this.f35921a;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        /* JADX INFO: renamed from: f */
        public int mo27716f() {
            return this.f35922b;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        /* JADX INFO: renamed from: g */
        public ContentInfo mo27717g() {
            return null;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getFlags() {
            return this.f35923c;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f35921a.getDescription());
            sb.append(", source=");
            sb.append(ContentInfoCompat.m27703g(this.f35922b));
            sb.append(", flags=");
            sb.append(ContentInfoCompat.m27701b(this.f35923c));
            if (this.f35924d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f35924d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f35925e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    ContentInfoCompat(Compat compat) {
        this.f35912a = compat;
    }

    /* JADX INFO: renamed from: a */
    static ClipData m27700a(ClipDescription clipDescription, List list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), (ClipData.Item) list.get(0));
        for (int i3 = 1; i3 < list.size(); i3++) {
            clipData.addItem((ClipData.Item) list.get(i3));
        }
        return clipData;
    }

    /* JADX INFO: renamed from: b */
    static String m27701b(int i3) {
        return (i3 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i3);
    }

    /* JADX INFO: renamed from: f */
    static Pair m27702f(ClipData clipData, androidx.core.util.Predicate predicate) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
            ClipData.Item itemAt = clipData.getItemAt(i3);
            if (predicate.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        if (arrayList == null) {
            return Pair.create(null, clipData);
        }
        return arrayList2 == null ? Pair.create(clipData, null) : Pair.create(m27700a(clipData.getDescription(), arrayList), m27700a(clipData.getDescription(), arrayList2));
    }

    /* JADX INFO: renamed from: g */
    static String m27703g(int i3) {
        if (i3 == 0) {
            return "SOURCE_APP";
        }
        if (i3 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i3 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i3 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i3 != 4) {
            return i3 != 5 ? String.valueOf(i3) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    /* JADX INFO: renamed from: i */
    public static ContentInfoCompat m27704i(ContentInfo contentInfo) {
        return new ContentInfoCompat(new Compat31Impl(contentInfo));
    }

    /* JADX INFO: renamed from: c */
    public ClipData m27705c() {
        return this.f35912a.mo27715b();
    }

    /* JADX INFO: renamed from: d */
    public int m27706d() {
        return this.f35912a.getFlags();
    }

    /* JADX INFO: renamed from: e */
    public int m27707e() {
        return this.f35912a.mo27716f();
    }

    /* JADX INFO: renamed from: h */
    public ContentInfo m27708h() {
        ContentInfo contentInfoMo27717g = this.f35912a.mo27717g();
        Objects.requireNonNull(contentInfoMo27717g);
        return AbstractC2045a.m28281a(contentInfoMo27717g);
    }

    public String toString() {
        return this.f35912a.toString();
    }
}
