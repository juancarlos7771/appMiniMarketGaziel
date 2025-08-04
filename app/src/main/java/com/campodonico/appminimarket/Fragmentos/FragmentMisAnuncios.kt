package com.campodonico.appminimarket.Fragmentos

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener
import com.campodonico.appminimarket.R
import com.campodonico.appminimarket.databinding.FragmentMisAnunciosBinding
import com.google.firebase.auth.FirebaseAuth


class FragmentMisAnuncios : Fragment() {

    private lateinit var binding : FragmentMisAnunciosBinding
    private lateinit var mContext : Context


    override fun onAttach(context: Context) {
        this.mContext = context
        super.onAttach(context)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        binding = FragmentMisAnunciosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val firebaseAuth = FirebaseAuth.getInstance()
        val usuarioActual = firebaseAuth.currentUser

        if (usuarioActual != null) {
            val emailUsuario = usuarioActual.email
            val uidUsuario = usuarioActual.uid

            if (emailUsuario == "campodonicorivera@gmail.com" && uidUsuario == "Ejwj5IPif2aIIzHL4IfIJE8Ctq63") {
                configurarTabs(true) // Mostrar ambas pestañas
            } else {
                configurarTabs(false) // Mostrar solo "Favoritos"
            }
        } else {
            configurarTabs(false) // Mostrar solo "Favoritos"
        }
    }

    // Método para configurar las pestañas dinámicamente
    private fun configurarTabs(mostrarMisAnuncios: Boolean) {
        binding.tabLayout.removeAllTabs() // Limpia las pestañas existentes

        if (mostrarMisAnuncios) {
            binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Mis anuncios"))
        }

        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Favoritos"))

        // Actualiza el ViewPager para que coincida con las pestañas
        configurarViewPager(mostrarMisAnuncios)
    }

    // Método para configurar el ViewPager
    private fun configurarViewPager(mostrarMisAnuncios: Boolean) {
        val fragmentList = mutableListOf<Fragment>()

        if (mostrarMisAnuncios) {
            fragmentList.add(Mis_Anuncios_Publicados_Fragment())
        }

        fragmentList.add(Fav_Anuncios_Fragment())

        val adapter = object : FragmentStateAdapter(childFragmentManager, lifecycle) {
            override fun createFragment(position: Int): Fragment {
                return fragmentList[position]
            }

            override fun getItemCount(): Int {
                return fragmentList.size
            }
        }

        binding.viewPager.adapter = adapter

        // Vincula el TabLayout con el ViewPager
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.tabLayout.selectTab(binding.tabLayout.getTabAt(position))
            }
        })

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                binding.viewPager.currentItem = tab.position
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }
}