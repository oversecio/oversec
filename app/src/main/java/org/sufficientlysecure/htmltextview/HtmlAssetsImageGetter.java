package org.sufficientlysecure.htmltextview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;

public class HtmlAssetsImageGetter implements Html.ImageGetter {
    public HtmlAssetsImageGetter(Context context) {
    }

    @Override
    public Drawable getDrawable(String source) {
        return null;
    }
}
