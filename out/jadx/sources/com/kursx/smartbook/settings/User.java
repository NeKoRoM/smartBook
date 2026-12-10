package com.kursx.smartbook.settings;

import android.database.sqlite.SQLiteDatabaseLockedException;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.IgnoreExtraProperties;
import com.google.gson.Gson;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@IgnoreExtraProperties
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0002J8\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'H\u0002J\u0016\u0010.\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)J8\u0010/\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002Rn\u0010\u0004\u001aV\u0012\u0004\u0012\u00020\u0006\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00070\u0005j*\u0012\u0004\u0012\u00020\u0006\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0007`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R6\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000b¨\u00061"}, m150671d2 = {"Lcom/kursx/smartbook/settings/User;", "", "<init>", "()V", "synchronizedBookmarks", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getSynchronizedBookmarks", "()Ljava/util/HashMap;", "setSynchronizedBookmarks", "(Ljava/util/HashMap;)V", "readingTime", "", "getReadingTime", "()I", "setReadingTime", "(I)V", "time", "", "getTime", "setTime", "refreshTime", "", "bookStatisticsRepository", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "prefs", "Lcom/kursx/smartbook/prefs/Preferences;", "refreshBookmarks", "bookmarksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "format", "string", "reverceFormat", "process", "email", "dbHelper", "Lcom/kursx/smartbook/db/DatabaseHelper;", "networkManager", "Lcom/kursx/smartbook/shared/NetworkManager;", "getBookmarksForSynchronization", "", "Lcom/kursx/smartbook/db/table/Bookmark;", "book", "synchronise", "create", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class User {
    private int readingTime;

    @NotNull
    private HashMap<String, HashMap<String, String>> synchronizedBookmarks = new HashMap<>();

    @NotNull
    private HashMap<String, Long> time = new HashMap<>();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ[\u0010\u001d\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/User$Companion;", "", "<init>", "()V", "", "email", "Lcom/google/firebase/database/DatabaseReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/google/firebase/database/DatabaseReference;", "mail", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "userEmailProvider", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lkotlin/Function0;", "", "onComplete", "Ljava/lang/Runnable;", "onFail", "c", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/auth/UserEmailProvider;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/db/DatabaseHelper;Lkotlin/jvm/functions/Function0;Ljava/lang/Runnable;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final String m106773a(String mail) {
            return StringsKt.m157963J(StringsKt.m157963J(mail, "@", "~", false, 4, null), ".", "|", false, 4, null);
        }

        /* JADX INFO: renamed from: b */
        private final DatabaseReference m106774b(String email) {
            DatabaseReference databaseReferenceM83715f = FirebaseDatabase.m83711c().m83715f(m106773a(email));
            Intrinsics.m151743i(databaseReferenceM83715f, "getReference(...)");
            return databaseReferenceM83715f;
        }

        /* JADX INFO: renamed from: c */
        public final void m106776c(ReadingTimeRepository readingTimeRepository, NetworkManager networkManager, Preferences prefs, UserEmailProvider userEmailProvider, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper dbHelper, Function0 onComplete, Runnable onFail) {
            Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
            Intrinsics.m151744j(networkManager, "networkManager");
            Intrinsics.m151744j(prefs, "prefs");
            Intrinsics.m151744j(userEmailProvider, "userEmailProvider");
            Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
            Intrinsics.m151744j(dbHelper, "dbHelper");
            String strM100153a = userEmailProvider.m100153a();
            if (strM100153a != null) {
                FirebaseDatabase.m83711c().m83716h();
                m106774b(strM100153a).m83733c(new User$Companion$save$1(strM100153a, bookStatisticsRepository, dbHelper, prefs, networkManager, readingTimeRepository, onComplete, onFail));
            } else if (onFail != null) {
                onFail.run();
            }
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.User$refreshTime$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.User$refreshTime$1", m151441f = "User.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    static final class C153651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f115552l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ BookStatisticsRepository f115553m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ BookStatisticsEntity f115554n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C153651(BookStatisticsRepository bookStatisticsRepository, BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
            super(2, continuation);
            this.f115553m = bookStatisticsRepository;
            this.f115554n = bookStatisticsEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C153651(this.f115553m, this.f115554n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C153651) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f115552l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BookStatisticsRepository bookStatisticsRepository = this.f115553m;
                BookStatisticsEntity bookStatisticsEntity = this.f115554n;
                this.f115552l = 1;
                if (bookStatisticsRepository.m101562p(bookStatisticsEntity, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void create(String email, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper dbHelper, Preferences prefs, NetworkManager networkManager, ReadingTimeRepository readingTimeRepository) {
        process(email, bookStatisticsRepository, dbHelper, prefs, networkManager, readingTimeRepository);
        synchronise(email, networkManager);
    }

    private final String format(String string) {
        return new Regex("[/#$\\[\\]]").m157912j(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(string, ".", "|", false, 4, null), " ", "_", false, 4, null), "\n", "_", false, 4, null), "");
    }

    private final List<Bookmark> getBookmarksForSynchronization(String book, DatabaseHelper dbHelper) {
        return dbHelper.getBookmarksDao().mo101413h(book);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void process(String email, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper dbHelper, Preferences prefs, NetworkManager networkManager, ReadingTimeRepository readingTimeRepository) {
        boolean z2;
        refreshTime(bookStatisticsRepository, readingTimeRepository, prefs);
        Iterator it = new ArrayList(this.synchronizedBookmarks.keySet()).iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.m151741g(str);
            List<Bookmark> bookmarksForSynchronization = getBookmarksForSynchronization(StringsKt.m157963J(str, "|", ".", false, 4, null), dbHelper);
            HashMap<String, String> map = this.synchronizedBookmarks.get(str);
            Intrinsics.m151741g(map);
            HashMap<String, String> map2 = map;
            Iterator it2 = new ArrayList(map2.keySet()).iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                Intrinsics.m151741g(str2);
                String strSubstring = StringsKt.m157963J(str2, "|", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, false, 4, null).substring(1);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                String strJ = StringsKt.m157963J(str, "|", ".", false, 4, null);
                Bookmark.Companion companion = Bookmark.INSTANCE;
                String str3 = map2.get(str2);
                Intrinsics.m151741g(str3);
                Triple tripleM101764a = companion.m101764a(str3);
                Iterator<Bookmark> it3 = bookmarksForSynchronization.iterator();
                boolean z3 = false;
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = z3;
                        break;
                    }
                    Bookmark next = it3.next();
                    if (!next.getIsDeleted()) {
                        if (Intrinsics.m151739e(next.getChapterPath(), strSubstring) && next.getTime() >= ((Number) tripleM101764a.m150702g()).longValue()) {
                            z2 = true;
                            break;
                        }
                    } else {
                        map2.remove(str2);
                        z3 = true;
                    }
                }
                if (!z2) {
                    dbHelper.getBookmarksDao().mo101422q(strJ, strSubstring, ((Number) tripleM101764a.m150701f()).intValue(), ((Number) tripleM101764a.m150702g()).longValue(), ((Boolean) tripleM101764a.m150703i()).booleanValue());
                }
            }
        }
        dbHelper.getBookmarksDao().mo101415j();
        refreshBookmarks(dbHelper.getBookmarksDao());
        synchronise(email, networkManager);
    }

    private final void refreshBookmarks(BookmarksDao bookmarksDao) {
        this.synchronizedBookmarks = new HashMap<>();
        for (Bookmark bookmark : bookmarksDao.mo101416k()) {
            String str = format(bookmark.getBookFilename());
            if (bookmark.getChapterPath().length() != 0 && bookmark.getTime() != 0) {
                if (!this.synchronizedBookmarks.containsKey(str)) {
                    this.synchronizedBookmarks.put(str, new HashMap<>());
                }
                HashMap<String, String> map = this.synchronizedBookmarks.get(str);
                Intrinsics.m151741g(map);
                map.put("_" + StringsKt.m157963J(bookmark.getChapterPath(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "|", false, 4, null), bookmark.m101763r());
            }
        }
    }

    private final void refreshTime(BookStatisticsRepository bookStatisticsRepository, ReadingTimeRepository readingTimeRepository, Preferences prefs) {
        Iterator it = readingTimeRepository.mo101612r().iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            String str = (String) next;
            String str2 = format(str);
            long jLongValue = ((Number) BuildersKt__BuildersKt.m158290b(null, new User$refreshTime$bookTimeSeconds$1(readingTimeRepository, str, null), 1, null)).longValue();
            this.readingTime += (int) jLongValue;
            if (this.time.containsKey(str2)) {
                HashMap<String, Long> map = this.time;
                Long l2 = map.get(str2);
                Intrinsics.m151741g(l2);
                map.put(str2, Long.valueOf(l2.longValue() + jLongValue));
            } else {
                this.time.put(str2, Long.valueOf(jLongValue));
            }
            readingTimeRepository.mo101606l(str);
        }
        for (String str3 : this.time.keySet()) {
            Intrinsics.m151743i(str3, "next(...)");
            String str4 = str3;
            BookStatisticsEntity bookStatisticsEntity = (BookStatisticsEntity) BuildersKt__BuildersKt.m158290b(null, new User$refreshTime$statistics$1(bookStatisticsRepository, reverceFormat(str4), null), 1, null);
            Long l3 = this.time.get(str4);
            Intrinsics.m151741g(l3);
            bookStatisticsEntity.m101746y((int) l3.longValue());
            try {
                BuildersKt__BuildersKt.m158290b(null, new C153651(bookStatisticsRepository, bookStatisticsEntity, null), 1, null);
            } catch (SQLiteDatabaseLockedException e3) {
                e3.printStackTrace();
            }
        }
        this.readingTime += readingTimeRepository.mo101608n();
        readingTimeRepository.mo101611q();
        prefs.m104929A(SBKey.READ_TIME.f112654c, this.readingTime);
    }

    private final String reverceFormat(String string) {
        return StringsKt.m157963J(string, "|", ".", false, 4, null);
    }

    public final int getReadingTime() {
        return this.readingTime;
    }

    @NotNull
    public final HashMap<String, HashMap<String, String>> getSynchronizedBookmarks() {
        return this.synchronizedBookmarks;
    }

    @NotNull
    public final HashMap<String, Long> getTime() {
        return this.time;
    }

    public final void setReadingTime(int i3) {
        this.readingTime = i3;
    }

    public final void setSynchronizedBookmarks(@NotNull HashMap<String, HashMap<String, String>> map) {
        Intrinsics.m151744j(map, "<set-?>");
        this.synchronizedBookmarks = map;
    }

    public final void setTime(@NotNull HashMap<String, Long> map) {
        Intrinsics.m151744j(map, "<set-?>");
        this.time = map;
    }

    public final void synchronise(@NotNull String email, @NotNull NetworkManager networkManager) {
        Intrinsics.m151744j(email, "email");
        Intrinsics.m151744j(networkManager, "networkManager");
        if (networkManager.m108359b()) {
            FirebaseDatabase firebaseDatabaseM83711c = FirebaseDatabase.m83711c();
            Intrinsics.m151743i(firebaseDatabaseM83711c, "getInstance(...)");
            try {
                DatabaseReference databaseReferenceM83715f = firebaseDatabaseM83711c.m83715f(StringsKt.m157963J(StringsKt.m157963J(email, "@", "~", false, 4, null), ".", "|", false, 4, null));
                Intrinsics.m151743i(databaseReferenceM83715f, "getReference(...)");
                databaseReferenceM83715f.m83706o(this);
            } catch (DatabaseException e3) {
                String strM87090v = new Gson().m87090v(this);
                Intrinsics.m151743i(strM87090v, "toJson(...)");
                LoggerKt.m108355b(e3, new Regex("\\d").m157912j(strM87090v, ""));
                Unit unit = Unit.f175455a;
            }
        }
    }
}
