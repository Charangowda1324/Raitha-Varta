package com.raithavarta.ui.expert

import android.os.Bundle
import com.raithavarta.R
import com.raithavarta.ui.BaseActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ExpertAskActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expert_ask)
        if (savedInstanceState == null) supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer, ExpertAskFragment()).commit()
    }
}
