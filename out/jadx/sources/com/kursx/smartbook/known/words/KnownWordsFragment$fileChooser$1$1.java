package com.kursx.smartbook.known.words;

import android.content.Context;
import android.net.Uri;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.files.ContentManager;
import java.io.File;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.KnownWordsFragment$fileChooser$1$1", m151441f = "KnownWordsFragment.kt", m151442l = {63, 79}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class KnownWordsFragment$fileChooser$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f110670l;

    /* JADX INFO: renamed from: m */
    Object f110671m;

    /* JADX INFO: renamed from: n */
    int f110672n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Uri f110673o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ KnownWordsFragment f110674p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsFragment$fileChooser$1$1(Uri uri, KnownWordsFragment knownWordsFragment, Continuation continuation) {
        super(2, continuation);
        this.f110673o = uri;
        this.f110674p = knownWordsFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final File m103713o(KnownWordsFragment knownWordsFragment, String str) {
        File file = new File(knownWordsFragment.requireActivity().getCacheDir(), str);
        file.delete();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m103714t(HashMap map, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        if (StringUtil.f107087a.m101065h(lowerCase)) {
            Object obj = map.get(lowerCase);
            if (obj == null) {
                obj = 0;
            }
            map.put(lowerCase, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final CharSequence m103715u(Map.Entry entry) {
        Object key = entry.getKey();
        Intrinsics.m151743i(key, "<get-key>(...)");
        return (CharSequence) key;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsFragment$fileChooser$1$1(this.f110673o, this.f110674p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsFragment$fileChooser$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM101081c;
        KnownWordsFragment knownWordsFragment;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110672n;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                objM101081c = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                knownWordsFragment = (KnownWordsFragment) this.f110670l;
                try {
                    ResultKt.m150695b(obj);
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    Context contextRequireContext = knownWordsFragment.requireContext();
                    Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                    ContextExtensionsKt.m101034f(contextRequireContext, "OutOfMemoryError: " + e.getMessage(), 0, 2, null);
                }
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        ContentManager contentManager = ContentManager.f107101a;
        Uri uri = this.f110673o;
        Context contextRequireContext2 = this.f110674p.requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        final KnownWordsFragment knownWordsFragment2 = this.f110674p;
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.known.words.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnownWordsFragment$fileChooser$1$1.m103713o(knownWordsFragment2, (String) obj2);
            }
        };
        this.f110672n = 1;
        objM101081c = contentManager.m101081c(uri, contextRequireContext2, function1, this);
        if (objM101081c == objF) {
            return objF;
        }
        File file = (File) objM101081c;
        if (file != null) {
            KnownWordsFragment knownWordsFragment3 = this.f110674p;
            try {
                final HashMap map = new HashMap();
                for (String str : FilesKt.m151501g(file, null, 1, null)) {
                    StringUtil stringUtil = StringUtil.f107087a;
                    String str2 = knownWordsFragment3.language;
                    if (str2 == null) {
                        Intrinsics.m151734B("language");
                        str2 = null;
                    }
                    stringUtil.m101070m(str2, str, new Function1() { // from class: com.kursx.smartbook.known.words.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return KnownWordsFragment$fileChooser$1$1.m103714t(map, (String) obj2);
                        }
                    });
                }
                Set setEntrySet = map.entrySet();
                Intrinsics.m151743i(setEntrySet, "<get-entries>(...)");
                String strE0 = CollectionsKt.m151091E0(CollectionsKt.m151116d1(setEntrySet, new Comparator() { // from class: com.kursx.smartbook.known.words.KnownWordsFragment$fileChooser$1$1$invokeSuspend$lambda$8$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return ComparisonsKt.m151394d((Integer) ((Map.Entry) obj3).getValue(), (Integer) ((Map.Entry) obj2).getValue());
                    }
                }), ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.known.words.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return KnownWordsFragment$fileChooser$1$1.m103715u((Map.Entry) obj2);
                    }
                }, 30, null);
                Channel channel = knownWordsFragment3.dataChannel;
                this.f110670l = knownWordsFragment3;
                this.f110671m = strE0;
                this.f110672n = 2;
                if (channel.mo147631H(strE0, this) == objF) {
                    return objF;
                }
            } catch (OutOfMemoryError e4) {
                e = e4;
                knownWordsFragment = knownWordsFragment3;
                Context contextRequireContext3 = knownWordsFragment.requireContext();
                Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
                ContextExtensionsKt.m101034f(contextRequireContext3, "OutOfMemoryError: " + e.getMessage(), 0, 2, null);
            }
        }
        return Unit.f175455a;
    }
}
