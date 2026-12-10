package com.kursx.smartbook.load;

import android.net.Uri;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.LoadActivity$handleIntent$1", m151441f = "LoadActivity.kt", m151442l = {223, 231}, m151443m = "invokeSuspend")
final class LoadActivity$handleIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111051l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoadActivity f111052m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Uri f111053n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoadActivity$handleIntent$1(LoadActivity loadActivity, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.f111052m = loadActivity;
        this.f111053n = uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m103994k(final LoadActivity loadActivity, final int i3) {
        loadActivity.runOnUiThread(new Runnable() { // from class: com.kursx.smartbook.load.i
            @Override // java.lang.Runnable
            public final void run() {
                LoadActivity$handleIntent$1.m103995o(loadActivity, i3);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m103995o(LoadActivity loadActivity, int i3) {
        TextView textView = loadActivity.textView;
        if (textView == null) {
            Intrinsics.m151734B("textView");
            textView = null;
        }
        textView.setText(loadActivity.getString(com.kursx.smartbook.shared.R.string.f117847q5) + " " + i3 + "%");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoadActivity$handleIntent$1(this.f111052m, this.f111053n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LoadActivity$handleIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x020e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0214  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[Catch: all -> 0x001b, CancellationException -> 0x001e, IllegalArgumentException -> 0x0021, IOException -> 0x0024, FileNotFoundException -> 0x0027, ZipException -> 0x002a, OutOfMemoryError -> 0x002d, SecurityException -> 0x0030, TryCatch #2 {FileNotFoundException -> 0x0027, IOException -> 0x0024, IllegalArgumentException -> 0x0021, OutOfMemoryError -> 0x002d, SecurityException -> 0x0030, CancellationException -> 0x001e, ZipException -> 0x002a, all -> 0x001b, blocks: (B:6:0x0016, B:26:0x003b, B:32:0x0054, B:34:0x0058, B:36:0x005e, B:38:0x0066, B:39:0x006a, B:43:0x007e, B:45:0x009a, B:47:0x00a2, B:48:0x00a6, B:49:0x00d4, B:51:0x00dc, B:52:0x00e0, B:29:0x0042), top: B:108:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc A[Catch: all -> 0x001b, CancellationException -> 0x001e, IllegalArgumentException -> 0x0021, IOException -> 0x0024, FileNotFoundException -> 0x0027, ZipException -> 0x002a, OutOfMemoryError -> 0x002d, SecurityException -> 0x0030, TryCatch #2 {FileNotFoundException -> 0x0027, IOException -> 0x0024, IllegalArgumentException -> 0x0021, OutOfMemoryError -> 0x002d, SecurityException -> 0x0030, CancellationException -> 0x001e, ZipException -> 0x002a, all -> 0x001b, blocks: (B:6:0x0016, B:26:0x003b, B:32:0x0054, B:34:0x0058, B:36:0x005e, B:38:0x0066, B:39:0x006a, B:43:0x007e, B:45:0x009a, B:47:0x00a2, B:48:0x00a6, B:49:0x00d4, B:51:0x00dc, B:52:0x00e0, B:29:0x0042), top: B:108:0x0010 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProgressBar progressBar;
        TextView textView;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111051l;
        ProgressBar progressBar2 = null;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                progressBar = this.f111052m.progressBar;
                if (progressBar == null) {
                    Intrinsics.m151734B("progressBar");
                } else {
                    progressBar2 = progressBar;
                }
                ViewExtensionsKt.m108795p(progressBar2);
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            final LoadActivity loadActivity = this.f111052m;
            Uri uri = this.f111053n;
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.load.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoadActivity$handleIntent$1.m103994k(loadActivity, ((Integer) obj2).intValue());
                }
            };
            this.f111051l = 1;
            obj = loadActivity.m103968Z0(uri, function1, this);
            if (obj == objF) {
                return objF;
            }
            File file = (File) obj;
            if (file != null && file.exists()) {
                TextView textView2 = this.f111052m.textView;
                if (textView2 == null) {
                    Intrinsics.m151734B("textView");
                    textView2 = null;
                }
                textView2.setText(file.getName());
                LoadActivity loadActivity2 = this.f111052m;
                this.f111051l = 2;
                if (loadActivity2.m103970b1(file, this) == objF) {
                    return objF;
                }
            } else if (file != null) {
                String name = file.getName();
                Intrinsics.m151743i(name, "getName(...)");
                FileExtension[] fileExtensionArrM101045a = FileExtension.INSTANCE.m101045a();
                if (StringExtensionsKt.m108763b(name, (FileExtension[]) Arrays.copyOf(fileExtensionArrM101045a, fileExtensionArrM101045a.length))) {
                    textView = this.f111052m.textView;
                    if (textView == null) {
                        Intrinsics.m151734B("textView");
                        textView = null;
                    }
                    textView.setText(this.f111052m.getString(com.kursx.smartbook.shared.R.string.f117685Z0));
                } else {
                    TextView textView3 = this.f111052m.textView;
                    if (textView3 == null) {
                        Intrinsics.m151734B("textView");
                        textView3 = null;
                    }
                    String string = this.f111052m.getString(com.kursx.smartbook.shared.R.string.f117514G0);
                    Intrinsics.m151743i(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{file.getName()}, 1));
                    Intrinsics.m151743i(str, "format(...)");
                    textView3.setText(str);
                    ViewExtensionsKt.m108797r(ActivityExtensionsKt.m108698e(this.f111052m, R.id.f111075a));
                }
            } else {
                textView = this.f111052m.textView;
                if (textView == null) {
                    Intrinsics.m151734B("textView");
                    textView = null;
                }
                textView.setText(this.f111052m.getString(com.kursx.smartbook.shared.R.string.f117685Z0));
            }
        } catch (FileNotFoundException e3) {
            TextView textView4 = this.f111052m.textView;
            if (textView4 == null) {
                Intrinsics.m151734B("textView");
                textView4 = null;
            }
            textView4.setText(this.f111052m.getString(com.kursx.smartbook.shared.R.string.f117685Z0));
            e3.printStackTrace();
        } catch (IOException e4) {
            TextView textView5 = this.f111052m.textView;
            if (textView5 == null) {
                Intrinsics.m151734B("textView");
                textView5 = null;
            }
            textView5.setText(IOExtensionsKt.m106298u(e4, this.f111052m.m103990X0(), this.f111052m.m103982P0(), this.f111052m.m103985S0()));
            e4.printStackTrace();
        } catch (IllegalArgumentException e5) {
            TextView textView6 = this.f111052m.textView;
            if (textView6 == null) {
                Intrinsics.m151734B("textView");
                textView6 = null;
            }
            String message = e5.getMessage();
            if (message == null) {
                message = "IllegalArgumentException";
            }
            textView6.setText(message);
            e5.printStackTrace();
        } catch (OutOfMemoryError e6) {
            TextView textView7 = this.f111052m.textView;
            if (textView7 == null) {
                Intrinsics.m151734B("textView");
                textView7 = null;
            }
            textView7.setText(this.f111052m.getString(com.kursx.smartbook.shared.R.string.f117709b5));
            e6.printStackTrace();
        } catch (SecurityException e7) {
            e7.printStackTrace();
            TextView textView8 = this.f111052m.textView;
            if (textView8 == null) {
                Intrinsics.m151734B("textView");
                textView8 = null;
            }
            String string2 = this.f111052m.getString(com.kursx.smartbook.shared.R.string.f117514G0);
            Intrinsics.m151743i(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{""}, 1));
            Intrinsics.m151743i(str2, "format(...)");
            textView8.setText(str2);
        } catch (CancellationException e8) {
            e8.printStackTrace();
            TextView textView9 = this.f111052m.textView;
            if (textView9 == null) {
                Intrinsics.m151734B("textView");
                textView9 = null;
            }
            String message2 = e8.getMessage();
            if (message2 == null) {
                message2 = "CancellationException";
            }
            textView9.setText(message2);
        } catch (ZipException e9) {
            TextView textView10 = this.f111052m.textView;
            if (textView10 == null) {
                Intrinsics.m151734B("textView");
                textView10 = null;
            }
            String message3 = e9.getMessage();
            if (message3 == null) {
                message3 = "ZipException";
            }
            textView10.setText(message3);
            e9.printStackTrace();
        } catch (Throwable th) {
            TextView textView11 = this.f111052m.textView;
            if (textView11 == null) {
                Intrinsics.m151734B("textView");
                textView11 = null;
            }
            String message4 = th.getMessage();
            if (message4 == null) {
                message4 = "Exception";
            }
            textView11.setText(message4);
            LoggerKt.m108356c(new Throwable("LoadActivity: " + this.f111053n, th), null, 2, null);
        }
        progressBar = this.f111052m.progressBar;
        if (progressBar == null) {
            Intrinsics.m151734B("progressBar");
        } else {
            progressBar2 = progressBar;
        }
        ViewExtensionsKt.m108795p(progressBar2);
        return Unit.f175455a;
    }
}
