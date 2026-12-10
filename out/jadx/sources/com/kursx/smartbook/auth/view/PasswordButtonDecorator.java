package com.kursx.smartbook.auth.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/auth/view/PasswordButtonDecorator;", "", "<init>", "()V", "Landroid/widget/EditText;", "editText", "Landroid/widget/ImageView;", "imageView", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/EditText;Landroid/widget/ImageView;)V", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PasswordButtonDecorator {

    /* JADX INFO: renamed from: a */
    public static final PasswordButtonDecorator f105982a = new PasswordButtonDecorator();

    private PasswordButtonDecorator() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m100259c(EditText editText, ImageView imageView, View view) {
        editText.setInputType(editText.getInputType() == 1 ? TsExtractor.TS_STREAM_TYPE_AC3 : 1);
        imageView.setSelected(editText.getInputType() == 1);
        editText.setSelection(ViewExtensionsKt.m108775H(editText).length());
    }

    /* JADX INFO: renamed from: b */
    public final void m100260b(final EditText editText, final ImageView imageView) {
        Intrinsics.m151744j(editText, "editText");
        Intrinsics.m151744j(imageView, "imageView");
        editText.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.auth.view.PasswordButtonDecorator$init$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                imageView.setVisibility(String.valueOf(s2).length() > 0 ? 0 : 8);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordButtonDecorator.m100259c(editText, imageView, view);
            }
        });
    }
}
