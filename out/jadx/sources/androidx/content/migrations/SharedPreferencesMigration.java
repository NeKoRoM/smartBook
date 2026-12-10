package androidx.content.migrations;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.content.core.DataMigration;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001+J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R3\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00178\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\b\u0010\u001aR9\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001e\u0010%R\u001c\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, m150671d2 = {"Landroidx/datastore/migrations/SharedPreferencesMigration;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/datastore/core/DataMigration;", "Landroid/content/Context;", "context", "", "name", "", "a", "(Landroid/content/Context;Ljava/lang/String;)V", "Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "prefsFile", "c", "(Ljava/io/File;)Ljava/io/File;", "currentData", "", "shouldMigrate", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrate", "cleanUp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "shouldRunMigration", "Lkotlin/Function3;", "Landroidx/datastore/migrations/SharedPreferencesView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function3;", "Landroid/content/Context;", "Ljava/lang/String;", "Landroid/content/SharedPreferences;", "e", "Lkotlin/Lazy;", "()Landroid/content/SharedPreferences;", "sharedPrefs", "", "f", "Ljava/util/Set;", "keySet", "Api24Impl", "datastore_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SharedPreferencesMigration<T> implements DataMigration<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 shouldRunMigration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function3 migrate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy sharedPrefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Set keySet;

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.datastore.migrations.SharedPreferencesMigration$1", m151441f = "SharedPreferencesMigration.kt", m151442l = {}, m151443m = "invokeSuspend")
    final class C21741 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: l */
        int f36510l;

        C21741(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C21741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation continuation) {
            return ((C21741) create(obj, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f36510l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return Boxing.m151433a(true);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$2 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.datastore.migrations.SharedPreferencesMigration$2", m151441f = "SharedPreferencesMigration.kt", m151442l = {}, m151443m = "invokeSuspend")
    final class C21752 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: l */
        int f36511l;

        C21752(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C21752(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation continuation) {
            return ((C21752) create(obj, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f36511l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return Boxing.m151433a(true);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$3 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.datastore.migrations.SharedPreferencesMigration$3", m151441f = "SharedPreferencesMigration.kt", m151442l = {}, m151443m = "invokeSuspend")
    final class C21763 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: l */
        int f36512l;

        C21763(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C21763(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation continuation) {
            return ((C21763) create(obj, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f36512l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return Boxing.m151433a(true);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$4 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, m150671d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", RequestConfiguration.MAX_AD_CONTENT_RATING_T}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    final class C21774 extends Lambda implements Function0<SharedPreferences> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Context f36513g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ String f36514h;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f36513g.getSharedPreferences(this.f36514h, 0);
            Intrinsics.m151743i(sharedPreferences, "context.getSharedPreferences(sharedPreferencesName, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/datastore/migrations/SharedPreferencesMigration$Api24Impl;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "name", "", "a", "(Landroid/content/Context;Ljava/lang/String;)Z", "datastore_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Api24Impl {

        /* JADX INFO: renamed from: a */
        public static final Api24Impl f36515a = new Api24Impl();

        private Api24Impl() {
        }

        @JvmStatic
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static final boolean m29017a(@NotNull Context context, @NotNull String name) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.datastore.migrations.SharedPreferencesMigration", m151441f = "SharedPreferencesMigration.kt", m151442l = {147}, m151443m = "shouldMigrate")
    static final class C21781 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f36516l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f36517m;

        /* JADX INFO: renamed from: o */
        int f36519o;

        C21781(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f36517m = obj;
            this.f36519o |= Integer.MIN_VALUE;
            return SharedPreferencesMigration.this.shouldMigrate(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29009a(Context context, String name) throws IOException {
        if (Build.VERSION.SDK_INT >= 24) {
            if (!Api24Impl.m29017a(context, name)) {
                throw new IOException(Intrinsics.m151753s("Unable to delete SharedPreferences: ", name));
            }
        } else {
            File fileM29012d = m29012d(context, name);
            File fileM29011c = m29011c(fileM29012d);
            fileM29012d.delete();
            fileM29011c.delete();
        }
    }

    /* JADX INFO: renamed from: b */
    private final SharedPreferences m29010b() {
        return (SharedPreferences) this.sharedPrefs.getValue();
    }

    /* JADX INFO: renamed from: c */
    private final File m29011c(File prefsFile) {
        return new File(Intrinsics.m151753s(prefsFile.getPath(), ".bak"));
    }

    /* JADX INFO: renamed from: d */
    private final File m29012d(Context context, String name) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), Intrinsics.m151753s(name, ".xml"));
    }

    @Override // androidx.content.core.DataMigration
    public Object cleanUp(Continuation continuation) throws IOException {
        Unit unit;
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = m29010b().edit();
        Set set = this.keySet;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (m29010b().getAll().isEmpty() && (context = this.context) != null && (str = this.name) != null) {
            m29009a(context, str);
        }
        Set set2 = this.keySet;
        if (set2 == null) {
            unit = null;
        } else {
            set2.clear();
            unit = Unit.f175455a;
        }
        return unit == IntrinsicsKt.m151432f() ? unit : Unit.f175455a;
    }

    @Override // androidx.content.core.DataMigration
    public Object migrate(Object obj, Continuation continuation) {
        return this.migrate.invoke(new SharedPreferencesView(m29010b(), this.keySet), obj, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.content.core.DataMigration
    public Object shouldMigrate(Object obj, Continuation continuation) {
        C21781 c21781;
        SharedPreferencesMigration<T> sharedPreferencesMigration;
        if (continuation instanceof C21781) {
            c21781 = (C21781) continuation;
            int i3 = c21781.f36519o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21781.f36519o = i3 - Integer.MIN_VALUE;
            } else {
                c21781 = new C21781(continuation);
            }
        } else {
            c21781 = new C21781(continuation);
        }
        Object objInvoke = c21781.f36517m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21781.f36519o;
        boolean z2 = true;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            Function2 function2 = this.shouldRunMigration;
            c21781.f36516l = this;
            c21781.f36519o = 1;
            objInvoke = function2.invoke(obj, c21781);
            if (objInvoke == objF) {
                return objF;
            }
            sharedPreferencesMigration = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sharedPreferencesMigration = (SharedPreferencesMigration) c21781.f36516l;
            ResultKt.m150695b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boxing.m151433a(false);
        }
        Set set = sharedPreferencesMigration.keySet;
        if (set == null) {
            Map<String, ?> all = sharedPreferencesMigration.m29010b().getAll();
            Intrinsics.m151743i(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z2 = false;
            }
        } else {
            Set set2 = set;
            SharedPreferences sharedPreferencesM29010b = sharedPreferencesMigration.m29010b();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z2 = false;
            } else {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    if (Boxing.m151433a(sharedPreferencesM29010b.contains((String) it.next())).booleanValue()) {
                    }
                }
                z2 = false;
            }
        }
        return Boxing.m151433a(z2);
    }
}
