package com.kursx.smartbook.settings.advanced;

import com.json.InterfaceC13347c3;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.kursx.smartbook.p211db.NewDBImport;
import com.kursx.smartbook.p211db.OldDBImport;
import com.kursx.smartbook.settings.p222vm.effect.AdvancedSettingsEffect;
import com.kursx.smartbook.shared.LoggerKt;
import io.appmetrica.analytics.BuildConfig;
import java.io.File;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2", m151441f = "ImportBackupInteractor.kt", m151442l = {63, 85, 88, 91, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, BuildConfig.API_LEVEL, 118}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ImportBackupInteractor$importDB$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f115853l;

    /* JADX INFO: renamed from: m */
    Object f115854m;

    /* JADX INFO: renamed from: n */
    Object f115855n;

    /* JADX INFO: renamed from: o */
    Object f115856o;

    /* JADX INFO: renamed from: p */
    Object f115857p;

    /* JADX INFO: renamed from: q */
    int f115858q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ File f115859r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ImportBackupInteractor f115860s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Function1 f115861t;

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2$2 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2$2", m151441f = "ImportBackupInteractor.kt", m151442l = {113}, m151443m = "invokeSuspend")
    static final class C153812 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        int f115862l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ NewDBImport f115863m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C153812(NewDBImport newDBImport, Continuation continuation) {
            super(1, continuation);
            this.f115863m = newDBImport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C153812(this.f115863m, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C153812) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f115862l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                NewDBImport newDBImport = this.f115863m;
                this.f115862l = 1;
                obj = newDBImport.m101365e(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2$3 */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2$3", m151441f = "ImportBackupInteractor.kt", m151442l = {119}, m151443m = "invokeSuspend")
    static final class C153823 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        int f115864l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ NewDBImport f115865m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C153823(NewDBImport newDBImport, Continuation continuation) {
            super(1, continuation);
            this.f115865m = newDBImport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C153823(this.f115865m, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C153823) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f115864l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                NewDBImport newDBImport = this.f115865m;
                this.f115864l = 1;
                obj = newDBImport.m101367h(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImportBackupInteractor$importDB$2(File file, ImportBackupInteractor importBackupInteractor, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f115859r = file;
        this.f115860s = importBackupInteractor;
        this.f115861t = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImportBackupInteractor$importDB$2(this.f115859r, this.f115860s, this.f115861t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ImportBackupInteractor$importDB$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:25:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x013a  */
    /* JADX WARN: Code duplicated, block: B:32:0x015e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x015f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0189  */
    /* JADX WARN: Code duplicated, block: B:38:0x01cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0209  */
    /* JADX WARN: Code duplicated, block: B:53:0x0261  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strB;
        Object objM107097j;
        File file;
        File file2;
        Function2 importBackupInteractor$importDB$2$process$1;
        String str;
        File file3;
        File file4;
        OldDBImport oldDBImport;
        Object objInvoke;
        String str2;
        Object objInvoke2;
        Function2 function2;
        String str3;
        OldDBImport oldDBImport2;
        File file5;
        File file6;
        String str4;
        Object objInvoke3;
        String str5;
        String str6;
        File file7;
        File file8;
        Function2 function3;
        NewDBImport newDBImport;
        C153812 c153812;
        Function2 function4;
        NewDBImport newDBImport2;
        Object objInvoke4;
        String str7;
        C153823 c153823;
        String str8;
        File file9;
        File file10;
        String str9;
        Object objF = IntrinsicsKt.m151432f();
        try {
            switch (this.f115858q) {
                case 0:
                    ResultKt.m150695b(obj);
                    ZipFile zipFile = new ZipFile(this.f115859r);
                    ImportBackupInteractor importBackupInteractor = this.f115860s;
                    this.f115858q = 1;
                    objM107097j = importBackupInteractor.m107097j(zipFile, this);
                    if (objM107097j == objF) {
                        return objF;
                    }
                    Pair pair = (Pair) objM107097j;
                    file = (File) pair.getFirst();
                    file2 = (File) pair.getSecond();
                    importBackupInteractor$importDB$2$process$1 = new ImportBackupInteractor$importDB$2$process$1(null);
                    if (file.exists()) {
                        oldDBImport = new OldDBImport(this.f115860s.context, this.f115860s.databaseHelper, this.f115860s.prefs, this.f115860s.booksDao);
                        ImportBackupInteractor$importDB$2$oldDBResult$resultWords$1 importBackupInteractor$importDB$2$oldDBResult$resultWords$1 = new ImportBackupInteractor$importDB$2$oldDBResult$resultWords$1(oldDBImport, null);
                        this.f115853l = file;
                        this.f115854m = file2;
                        this.f115855n = importBackupInteractor$importDB$2$process$1;
                        this.f115856o = oldDBImport;
                        this.f115858q = 2;
                        objInvoke = importBackupInteractor$importDB$2$process$1.invoke(importBackupInteractor$importDB$2$oldDBResult$resultWords$1, this);
                        if (objInvoke == objF) {
                            return objF;
                        }
                        str2 = (String) objInvoke;
                        ImportBackupInteractor$importDB$2$oldDBResult$resultTime$1 importBackupInteractor$importDB$2$oldDBResult$resultTime$1 = new ImportBackupInteractor$importDB$2$oldDBResult$resultTime$1(oldDBImport, null);
                        this.f115853l = file;
                        this.f115854m = file2;
                        this.f115855n = importBackupInteractor$importDB$2$process$1;
                        this.f115856o = oldDBImport;
                        this.f115857p = str2;
                        this.f115858q = 3;
                        objInvoke2 = importBackupInteractor$importDB$2$process$1.invoke(importBackupInteractor$importDB$2$oldDBResult$resultTime$1, this);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        File file11 = file2;
                        function2 = importBackupInteractor$importDB$2$process$1;
                        str3 = str2;
                        oldDBImport2 = oldDBImport;
                        file5 = file;
                        file6 = file11;
                        str4 = (String) objInvoke2;
                        ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1 importBackupInteractor$importDB$2$oldDBResult$resultBooks$1 = new ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1(oldDBImport2, this.f115860s, null);
                        this.f115853l = file5;
                        this.f115854m = file6;
                        this.f115855n = function2;
                        this.f115856o = str3;
                        this.f115857p = str4;
                        this.f115858q = 4;
                        objInvoke3 = function2.invoke(importBackupInteractor$importDB$2$oldDBResult$resultBooks$1, this);
                        if (objInvoke3 == objF) {
                            return objF;
                        }
                        Function2 function5 = function2;
                        str5 = str3;
                        str6 = str4;
                        file7 = file5;
                        file8 = file6;
                        function3 = function5;
                        str = str5 + "\n" + str6 + "\n" + ((String) objInvoke3) + "\n";
                        importBackupInteractor$importDB$2$process$1 = function3;
                        file4 = file8;
                        file3 = file7;
                    } else {
                        str = "";
                        file3 = file;
                        file4 = file2;
                    }
                    newDBImport = new NewDBImport(this.f115860s.context, this.f115860s.bookStatisticsRepository, this.f115860s.knownWordsRepository, this.f115860s.recommendationsRepository, SmartBookDatabase.INSTANCE.m101134a().getVersion());
                    c153812 = new C153812(newDBImport, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = importBackupInteractor$importDB$2$process$1;
                    this.f115856o = str;
                    this.f115857p = newDBImport;
                    this.f115858q = 5;
                    if (importBackupInteractor$importDB$2$process$1.invoke(c153812, this) == objF) {
                        return objF;
                    }
                    function4 = importBackupInteractor$importDB$2$process$1;
                    newDBImport2 = newDBImport;
                    ImportBackupInteractor$importDB$2$resultKnownWords$1 importBackupInteractor$importDB$2$resultKnownWords$1 = new ImportBackupInteractor$importDB$2$resultKnownWords$1(newDBImport2, this.f115860s, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = function4;
                    this.f115856o = str;
                    this.f115857p = newDBImport2;
                    this.f115858q = 6;
                    objInvoke4 = function4.invoke(importBackupInteractor$importDB$2$resultKnownWords$1, this);
                    if (objInvoke4 == objF) {
                        return objF;
                    }
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 1:
                    ResultKt.m150695b(obj);
                    objM107097j = obj;
                    Pair pair2 = (Pair) objM107097j;
                    file = (File) pair2.getFirst();
                    file2 = (File) pair2.getSecond();
                    importBackupInteractor$importDB$2$process$1 = new ImportBackupInteractor$importDB$2$process$1(null);
                    if (file.exists()) {
                        oldDBImport = new OldDBImport(this.f115860s.context, this.f115860s.databaseHelper, this.f115860s.prefs, this.f115860s.booksDao);
                        ImportBackupInteractor$importDB$2$oldDBResult$resultWords$1 importBackupInteractor$importDB$2$oldDBResult$resultWords$2 = new ImportBackupInteractor$importDB$2$oldDBResult$resultWords$1(oldDBImport, null);
                        this.f115853l = file;
                        this.f115854m = file2;
                        this.f115855n = importBackupInteractor$importDB$2$process$1;
                        this.f115856o = oldDBImport;
                        this.f115858q = 2;
                        objInvoke = importBackupInteractor$importDB$2$process$1.invoke(importBackupInteractor$importDB$2$oldDBResult$resultWords$2, this);
                        if (objInvoke == objF) {
                            return objF;
                        }
                        str2 = (String) objInvoke;
                        ImportBackupInteractor$importDB$2$oldDBResult$resultTime$1 importBackupInteractor$importDB$2$oldDBResult$resultTime$2 = new ImportBackupInteractor$importDB$2$oldDBResult$resultTime$1(oldDBImport, null);
                        this.f115853l = file;
                        this.f115854m = file2;
                        this.f115855n = importBackupInteractor$importDB$2$process$1;
                        this.f115856o = oldDBImport;
                        this.f115857p = str2;
                        this.f115858q = 3;
                        objInvoke2 = importBackupInteractor$importDB$2$process$1.invoke(importBackupInteractor$importDB$2$oldDBResult$resultTime$2, this);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        File file12 = file2;
                        function2 = importBackupInteractor$importDB$2$process$1;
                        str3 = str2;
                        oldDBImport2 = oldDBImport;
                        file5 = file;
                        file6 = file12;
                        str4 = (String) objInvoke2;
                        ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1 importBackupInteractor$importDB$2$oldDBResult$resultBooks$2 = new ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1(oldDBImport2, this.f115860s, null);
                        this.f115853l = file5;
                        this.f115854m = file6;
                        this.f115855n = function2;
                        this.f115856o = str3;
                        this.f115857p = str4;
                        this.f115858q = 4;
                        objInvoke3 = function2.invoke(importBackupInteractor$importDB$2$oldDBResult$resultBooks$2, this);
                        if (objInvoke3 == objF) {
                            return objF;
                        }
                        Function2 function6 = function2;
                        str5 = str3;
                        str6 = str4;
                        file7 = file5;
                        file8 = file6;
                        function3 = function6;
                        str = str5 + "\n" + str6 + "\n" + ((String) objInvoke3) + "\n";
                        importBackupInteractor$importDB$2$process$1 = function3;
                        file4 = file8;
                        file3 = file7;
                    } else {
                        str = "";
                        file3 = file;
                        file4 = file2;
                    }
                    newDBImport = new NewDBImport(this.f115860s.context, this.f115860s.bookStatisticsRepository, this.f115860s.knownWordsRepository, this.f115860s.recommendationsRepository, SmartBookDatabase.INSTANCE.m101134a().getVersion());
                    c153812 = new C153812(newDBImport, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = importBackupInteractor$importDB$2$process$1;
                    this.f115856o = str;
                    this.f115857p = newDBImport;
                    this.f115858q = 5;
                    if (importBackupInteractor$importDB$2$process$1.invoke(c153812, this) == objF) {
                        return objF;
                    }
                    function4 = importBackupInteractor$importDB$2$process$1;
                    newDBImport2 = newDBImport;
                    ImportBackupInteractor$importDB$2$resultKnownWords$1 importBackupInteractor$importDB$2$resultKnownWords$2 = new ImportBackupInteractor$importDB$2$resultKnownWords$1(newDBImport2, this.f115860s, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = function4;
                    this.f115856o = str;
                    this.f115857p = newDBImport2;
                    this.f115858q = 6;
                    objInvoke4 = function4.invoke(importBackupInteractor$importDB$2$resultKnownWords$2, this);
                    if (objInvoke4 == objF) {
                        return objF;
                    }
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 2:
                    OldDBImport oldDBImport3 = (OldDBImport) this.f115856o;
                    Function2 function7 = (Function2) this.f115855n;
                    file2 = (File) this.f115854m;
                    file = (File) this.f115853l;
                    ResultKt.m150695b(obj);
                    oldDBImport = oldDBImport3;
                    importBackupInteractor$importDB$2$process$1 = function7;
                    objInvoke = obj;
                    str2 = (String) objInvoke;
                    ImportBackupInteractor$importDB$2$oldDBResult$resultTime$1 importBackupInteractor$importDB$2$oldDBResult$resultTime$3 = new ImportBackupInteractor$importDB$2$oldDBResult$resultTime$1(oldDBImport, null);
                    this.f115853l = file;
                    this.f115854m = file2;
                    this.f115855n = importBackupInteractor$importDB$2$process$1;
                    this.f115856o = oldDBImport;
                    this.f115857p = str2;
                    this.f115858q = 3;
                    objInvoke2 = importBackupInteractor$importDB$2$process$1.invoke(importBackupInteractor$importDB$2$oldDBResult$resultTime$3, this);
                    if (objInvoke2 == objF) {
                        return objF;
                    }
                    File file13 = file2;
                    function2 = importBackupInteractor$importDB$2$process$1;
                    str3 = str2;
                    oldDBImport2 = oldDBImport;
                    file5 = file;
                    file6 = file13;
                    str4 = (String) objInvoke2;
                    ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1 importBackupInteractor$importDB$2$oldDBResult$resultBooks$3 = new ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1(oldDBImport2, this.f115860s, null);
                    this.f115853l = file5;
                    this.f115854m = file6;
                    this.f115855n = function2;
                    this.f115856o = str3;
                    this.f115857p = str4;
                    this.f115858q = 4;
                    objInvoke3 = function2.invoke(importBackupInteractor$importDB$2$oldDBResult$resultBooks$3, this);
                    if (objInvoke3 == objF) {
                        return objF;
                    }
                    Function2 function8 = function2;
                    str5 = str3;
                    str6 = str4;
                    file7 = file5;
                    file8 = file6;
                    function3 = function8;
                    str = str5 + "\n" + str6 + "\n" + ((String) objInvoke3) + "\n";
                    importBackupInteractor$importDB$2$process$1 = function3;
                    file4 = file8;
                    file3 = file7;
                    newDBImport = new NewDBImport(this.f115860s.context, this.f115860s.bookStatisticsRepository, this.f115860s.knownWordsRepository, this.f115860s.recommendationsRepository, SmartBookDatabase.INSTANCE.m101134a().getVersion());
                    c153812 = new C153812(newDBImport, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = importBackupInteractor$importDB$2$process$1;
                    this.f115856o = str;
                    this.f115857p = newDBImport;
                    this.f115858q = 5;
                    if (importBackupInteractor$importDB$2$process$1.invoke(c153812, this) == objF) {
                        return objF;
                    }
                    function4 = importBackupInteractor$importDB$2$process$1;
                    newDBImport2 = newDBImport;
                    ImportBackupInteractor$importDB$2$resultKnownWords$1 importBackupInteractor$importDB$2$resultKnownWords$3 = new ImportBackupInteractor$importDB$2$resultKnownWords$1(newDBImport2, this.f115860s, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = function4;
                    this.f115856o = str;
                    this.f115857p = newDBImport2;
                    this.f115858q = 6;
                    objInvoke4 = function4.invoke(importBackupInteractor$importDB$2$resultKnownWords$3, this);
                    if (objInvoke4 == objF) {
                        return objF;
                    }
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 3:
                    str3 = (String) this.f115857p;
                    oldDBImport2 = (OldDBImport) this.f115856o;
                    function2 = (Function2) this.f115855n;
                    file6 = (File) this.f115854m;
                    file5 = (File) this.f115853l;
                    ResultKt.m150695b(obj);
                    objInvoke2 = obj;
                    str4 = (String) objInvoke2;
                    ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1 importBackupInteractor$importDB$2$oldDBResult$resultBooks$4 = new ImportBackupInteractor$importDB$2$oldDBResult$resultBooks$1(oldDBImport2, this.f115860s, null);
                    this.f115853l = file5;
                    this.f115854m = file6;
                    this.f115855n = function2;
                    this.f115856o = str3;
                    this.f115857p = str4;
                    this.f115858q = 4;
                    objInvoke3 = function2.invoke(importBackupInteractor$importDB$2$oldDBResult$resultBooks$4, this);
                    if (objInvoke3 == objF) {
                        return objF;
                    }
                    Function2 function9 = function2;
                    str5 = str3;
                    str6 = str4;
                    file7 = file5;
                    file8 = file6;
                    function3 = function9;
                    str = str5 + "\n" + str6 + "\n" + ((String) objInvoke3) + "\n";
                    importBackupInteractor$importDB$2$process$1 = function3;
                    file4 = file8;
                    file3 = file7;
                    newDBImport = new NewDBImport(this.f115860s.context, this.f115860s.bookStatisticsRepository, this.f115860s.knownWordsRepository, this.f115860s.recommendationsRepository, SmartBookDatabase.INSTANCE.m101134a().getVersion());
                    c153812 = new C153812(newDBImport, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = importBackupInteractor$importDB$2$process$1;
                    this.f115856o = str;
                    this.f115857p = newDBImport;
                    this.f115858q = 5;
                    if (importBackupInteractor$importDB$2$process$1.invoke(c153812, this) == objF) {
                        return objF;
                    }
                    function4 = importBackupInteractor$importDB$2$process$1;
                    newDBImport2 = newDBImport;
                    ImportBackupInteractor$importDB$2$resultKnownWords$1 importBackupInteractor$importDB$2$resultKnownWords$4 = new ImportBackupInteractor$importDB$2$resultKnownWords$1(newDBImport2, this.f115860s, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = function4;
                    this.f115856o = str;
                    this.f115857p = newDBImport2;
                    this.f115858q = 6;
                    objInvoke4 = function4.invoke(importBackupInteractor$importDB$2$resultKnownWords$4, this);
                    if (objInvoke4 == objF) {
                        return objF;
                    }
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 4:
                    str6 = (String) this.f115857p;
                    String str10 = (String) this.f115856o;
                    Function2 function10 = (Function2) this.f115855n;
                    File file14 = (File) this.f115854m;
                    File file15 = (File) this.f115853l;
                    ResultKt.m150695b(obj);
                    file7 = file15;
                    file8 = file14;
                    function3 = function10;
                    str5 = str10;
                    objInvoke3 = obj;
                    str = str5 + "\n" + str6 + "\n" + ((String) objInvoke3) + "\n";
                    importBackupInteractor$importDB$2$process$1 = function3;
                    file4 = file8;
                    file3 = file7;
                    newDBImport = new NewDBImport(this.f115860s.context, this.f115860s.bookStatisticsRepository, this.f115860s.knownWordsRepository, this.f115860s.recommendationsRepository, SmartBookDatabase.INSTANCE.m101134a().getVersion());
                    c153812 = new C153812(newDBImport, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = importBackupInteractor$importDB$2$process$1;
                    this.f115856o = str;
                    this.f115857p = newDBImport;
                    this.f115858q = 5;
                    if (importBackupInteractor$importDB$2$process$1.invoke(c153812, this) == objF) {
                        return objF;
                    }
                    function4 = importBackupInteractor$importDB$2$process$1;
                    newDBImport2 = newDBImport;
                    ImportBackupInteractor$importDB$2$resultKnownWords$1 importBackupInteractor$importDB$2$resultKnownWords$5 = new ImportBackupInteractor$importDB$2$resultKnownWords$1(newDBImport2, this.f115860s, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = function4;
                    this.f115856o = str;
                    this.f115857p = newDBImport2;
                    this.f115858q = 6;
                    objInvoke4 = function4.invoke(importBackupInteractor$importDB$2$resultKnownWords$5, this);
                    if (objInvoke4 == objF) {
                        return objF;
                    }
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 5:
                    newDBImport2 = (NewDBImport) this.f115857p;
                    str = (String) this.f115856o;
                    function4 = (Function2) this.f115855n;
                    file4 = (File) this.f115854m;
                    file3 = (File) this.f115853l;
                    ResultKt.m150695b(obj);
                    ImportBackupInteractor$importDB$2$resultKnownWords$1 importBackupInteractor$importDB$2$resultKnownWords$6 = new ImportBackupInteractor$importDB$2$resultKnownWords$1(newDBImport2, this.f115860s, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = function4;
                    this.f115856o = str;
                    this.f115857p = newDBImport2;
                    this.f115858q = 6;
                    objInvoke4 = function4.invoke(importBackupInteractor$importDB$2$resultKnownWords$6, this);
                    if (objInvoke4 == objF) {
                        return objF;
                    }
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 6:
                    newDBImport2 = (NewDBImport) this.f115857p;
                    str = (String) this.f115856o;
                    function4 = (Function2) this.f115855n;
                    file4 = (File) this.f115854m;
                    file3 = (File) this.f115853l;
                    ResultKt.m150695b(obj);
                    objInvoke4 = obj;
                    str7 = (String) objInvoke4;
                    c153823 = new C153823(newDBImport2, null);
                    this.f115853l = file3;
                    this.f115854m = file4;
                    this.f115855n = str;
                    this.f115856o = str7;
                    this.f115857p = null;
                    this.f115858q = 7;
                    if (function4.invoke(c153823, this) == objF) {
                        return objF;
                    }
                    str8 = str;
                    file9 = file4;
                    file10 = file3;
                    str9 = str7;
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                case 7:
                    str9 = (String) this.f115856o;
                    str8 = (String) this.f115855n;
                    file9 = (File) this.f115854m;
                    file10 = (File) this.f115853l;
                    ResultKt.m150695b(obj);
                    file10.delete();
                    file9.delete();
                    this.f115859r.delete();
                    this.f115861t.invoke(AdvancedSettingsEffect.HideProgressDialog.f117144a);
                    this.f115861t.invoke(new AdvancedSettingsEffect.ShowResultDialog(str8 + "\n" + str9));
                    return Unit.f175455a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (ZipException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            Function1 function1 = this.f115861t;
            String message = e3.getMessage();
            if (message != null) {
                strB = message + "\n" + ExceptionsKt.m150663b(e3);
                if (strB == null) {
                    strB = ExceptionsKt.m150663b(e3);
                }
            } else {
                strB = ExceptionsKt.m150663b(e3);
            }
            function1.invoke(new AdvancedSettingsEffect.ShowResultDialog(strB));
            return Unit.f175455a;
        }
    }
}
