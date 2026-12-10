package com.mbridge.msdk.newreward.player.view.floatview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.player.presenter.AbsPresenter;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class AlertTempleView extends FrameLayout {
    public static final int TYPE_IV = 0;
    public static final int TYPE_PL = 2;
    public static final int TYPE_RV = 1;
    private final String TAG;
    private final View.OnClickListener buttonClickListener;
    String closeBtnText;
    Button closeButton;
    String content;
    TextView contentView;
    String continueBtnText;
    Button continueButton;
    public AbsPresenter mPresenter;
    String title;
    TextView titleView;

    @Retention(RetentionPolicy.SOURCE)
    @interface AlertType {
    }

    public AlertTempleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "AlertTempleView";
        this.title = "";
        this.content = "";
        this.closeBtnText = "";
        this.continueBtnText = "";
        this.buttonClickListener = new View.OnClickListener() { // from class: com.mbridge.msdk.newreward.player.view.floatview.AlertTempleView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbsPresenter absPresenter = AlertTempleView.this.mPresenter;
                if (absPresenter != null) {
                    absPresenter.click(view);
                }
            }
        };
        initView();
    }

    public AlertTempleView(@NonNull Context context, AbsPresenter absPresenter) {
        super(context);
        this.TAG = "AlertTempleView";
        this.title = "";
        this.content = "";
        this.closeBtnText = "";
        this.continueBtnText = "";
        this.buttonClickListener = new View.OnClickListener() { // from class: com.mbridge.msdk.newreward.player.view.floatview.AlertTempleView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbsPresenter absPresenter2 = AlertTempleView.this.mPresenter;
                if (absPresenter2 != null) {
                    absPresenter2.click(view);
                }
            }
        };
        this.mPresenter = absPresenter;
        initView();
    }

    private void initView() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundColor(-1073741824);
        setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.newreward.player.view.floatview.AlertTempleView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        View viewInflate = LayoutInflater.from(getContext()).inflate(C16526x.m113181a(getContext(), "mbridge_alertview_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) this, true);
        if (viewInflate != null) {
            this.titleView = (TextView) viewInflate.findViewById(C16526x.m113181a(getContext(), "mbridge_alertview_titleview", "id"));
            this.contentView = (TextView) viewInflate.findViewById(C16526x.m113181a(getContext(), "mbridge_alertview_contentview", "id"));
            this.closeButton = (Button) viewInflate.findViewById(C16526x.m113181a(getContext(), "mbridge_alertview_close_button", "id"));
            this.continueButton = (Button) viewInflate.findViewById(C16526x.m113181a(getContext(), "mbridge_alertview_continue_button", "id"));
            this.closeButton.setOnClickListener(this.buttonClickListener);
            this.continueButton.setOnClickListener(this.buttonClickListener);
        }
    }

    private void setIVAlertViewContent(int i3, String str) {
        try {
            this.title = C16497an.m113093a(getContext(), "MBridge_ConfirmTitle" + str, "").toString();
            this.content = C16497an.m113093a(getContext(), "MBridge_ConfirmContent" + str, "").toString();
            this.continueBtnText = C16497an.m113093a(getContext(), "MBridge_CancelText" + str, "").toString();
            this.closeBtnText = C16497an.m113093a(getContext(), "MBridge_ConfirmText" + str, "").toString();
        } catch (Exception e3) {
            C16489af.m112964a("AlertTempleView", e3.getMessage());
        }
        if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.content) && TextUtils.isEmpty(this.closeBtnText) && TextUtils.isEmpty(this.continueBtnText)) {
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                int i4 = C16393a.f123060H;
                this.title = i3 == i4 ? "Confirm" : "Tips";
                this.content = i3 == i4 ? "If you choose to continue, you will receive a reward after the end. Confirm closed?" : "If you choose to continue, you will receive a reward after the end. Whether to continue?";
                this.continueBtnText = "Continue";
                this.closeBtnText = i3 == i4 ? "Close" : "Cancel";
            } else {
                int i5 = C16393a.f123060H;
                this.title = i3 == i5 ? "确认关闭？" : "提示";
                this.content = i3 == i5 ? "如果你选择继续，结束后将会获得奖励。确认关闭吗？" : "如果你选择继续，结束后将会获得奖励。是否继续？";
                this.continueBtnText = "继续";
                this.closeBtnText = i3 == i5 ? "确认关闭" : "取消";
            }
        }
        setViewContent(this.title, this.content, this.closeBtnText, this.continueBtnText);
    }

    private void setPlayableAlertViewContent() {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        this.title = c16180gM111490b.m111391z();
        this.content = c16180gM111490b.m111387x();
        this.continueBtnText = c16180gM111490b.m111383v();
        this.closeBtnText = c16180gM111490b.m111389y();
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.content) && TextUtils.isEmpty(this.closeBtnText) && TextUtils.isEmpty(this.continueBtnText)) {
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.title = "Confirm to close? ";
                this.content = "You will not be rewarded after closing the window";
                this.closeBtnText = "Close it";
                this.continueBtnText = "Continue";
            } else {
                this.title = "确认关闭？";
                this.content = "关闭后您将不会获得任何奖励噢~ ";
                this.closeBtnText = "确认关闭";
                this.continueBtnText = "继续试玩";
            }
        }
        setViewContent(this.title, this.content, this.closeBtnText, this.continueBtnText);
    }

    private void setRVAlertViewContent(String str) {
        try {
            this.title = C16497an.m113093a(getContext(), "MBridge_ConfirmTitle" + str, "").toString();
            this.content = C16497an.m113093a(getContext(), "MBridge_ConfirmContent" + str, "").toString();
            this.continueBtnText = C16497an.m113093a(getContext(), "MBridge_CancelText" + str, "").toString();
            this.closeBtnText = C16497an.m113093a(getContext(), "MBridge_ConfirmText" + str, "").toString();
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.content) && TextUtils.isEmpty(this.closeBtnText) && TextUtils.isEmpty(this.continueBtnText) && c16180gM111490b != null) {
                this.title = c16180gM111490b.m111391z();
                this.content = c16180gM111490b.m111387x();
                this.closeBtnText = c16180gM111490b.m111389y();
                this.continueBtnText = c16180gM111490b.m111385w();
            }
            if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.content) && TextUtils.isEmpty(this.closeBtnText) && TextUtils.isEmpty(this.continueBtnText)) {
                String language = Locale.getDefault().getLanguage();
                if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                    this.title = "Confirm to close? ";
                    this.content = "You will not be rewarded after closing the window";
                    this.continueBtnText = "Continue";
                    this.closeBtnText = "Close it";
                } else {
                    this.title = "确认关闭？";
                    this.content = "关闭后您将不会获得任何奖励噢~ ";
                    this.continueBtnText = "继续观看";
                    this.closeBtnText = "确认关闭";
                }
            }
            setViewContent(this.title, this.content, this.closeBtnText, this.continueBtnText);
        } catch (Exception e3) {
            C16489af.m112964a("AlertTempleView", e3.getMessage());
        }
    }

    private void setViewContent(String str, String str2, String str3, String str4) {
        this.titleView.setText(str);
        this.contentView.setText(str2);
        this.closeButton.setText(str3);
        this.continueButton.setText(str4);
    }

    public void setAlertType(int i3, String str, int i4) {
        if (i3 == 0) {
            setIVAlertViewContent(i4, str);
        } else if (i3 == 1) {
            setRVAlertViewContent(str);
        } else if (i3 == 2) {
            setPlayableAlertViewContent();
        }
    }

    public void setPresenter(AbsPresenter absPresenter) {
        this.mPresenter = absPresenter;
    }
}
