package com.kursx.smartbook.load;

import android.net.Uri;
import com.kursx.smartbook.common.files.ContentManager;
import com.kursx.smartbook.common.files.FilesManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.LoadActivity$loadFile$2", m151441f = "LoadActivity.kt", m151442l = {361}, m151443m = "invokeSuspend")
final class LoadActivity$loadFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f111054l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Uri f111055m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LoadActivity f111056n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f111057o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoadActivity$loadFile$2(Uri uri, LoadActivity loadActivity, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f111055m = uri;
        this.f111056n = loadActivity;
        this.f111057o = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final File m103997i(LoadActivity loadActivity, String str) {
        return loadActivity.m103981O0().m101111f(str);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoadActivity$loadFile$2(this.f111055m, this.f111056n, this.f111057o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LoadActivity$loadFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111054l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String string = this.f111055m.toString();
            Intrinsics.m151743i(string, "toString(...)");
            if (StringsKt.m158007W(string, "smart-book.", false, 2, null)) {
                FilesManager filesManagerM103981O0 = this.f111056n.m103981O0();
                String lastPathSegment = this.f111055m.getLastPathSegment();
                Intrinsics.m151741g(lastPathSegment);
                File fileM101111f = filesManagerM103981O0.m101111f(lastPathSegment);
                LoadActivity loadActivity = this.f111056n;
                loadActivity.m103989W0().mo106078f(fileM101111f, this.f111057o);
                return fileM101111f;
            }
            if (!Intrinsics.m151739e(this.f111055m.getScheme(), "content")) {
                if (this.f111055m.getPath() == null) {
                    return null;
                }
                String path = this.f111055m.getPath();
                Intrinsics.m151741g(path);
                return new File(path);
            }
            ContentManager contentManager = ContentManager.f107101a;
            Uri uri = this.f111055m;
            final LoadActivity loadActivity2 = this.f111056n;
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.load.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoadActivity$loadFile$2.m103997i(loadActivity2, (String) obj2);
                }
            };
            this.f111054l = 1;
            obj = contentManager.m101081c(uri, loadActivity2, function1, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return (File) obj;
    }
}
