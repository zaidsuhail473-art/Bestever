package com.lumen.launcher.ui

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.annotation.ColorInt
import androidx.recyclerview.widget.RecyclerView
import com.lumen.launcher.databinding.ItemCategoryIconBinding
import com.lumen.launcher.model.LauncherCategory
import com.lumen.launcher.util.CategoryIcons

class CategoryBarAdapter(
    private val onCategoryClick: (LauncherCategory) -> Unit,
    private val onCategoryLongClick: ((LauncherCategory) -> Unit)? = null
) : RecyclerView.Adapter<CategoryBarAdapter.CategoryViewHolder>() {

    private var categories: List<LauncherCategory> = emptyList()
    private var selectedCategoryId: String = "social"

    @ColorInt
    private var activeTint: Int = 0xFFFFFFFF.toInt()
    @ColorInt
    private var inactiveTint: Int = 0x88FFFFFF.toInt()
    @ColorInt
    private var activeBgTint: Int = 0x26FFFFFF.toInt()

    fun submitCategories(list: List<LauncherCategory>, selectedId: String) {
        categories = list
        selectedCategoryId = selectedId
        notifyDataSetChanged()
    }

    fun setSelectedCategory(categoryId: String) {
        if (selectedCategoryId == categoryId) return
        val oldIndex = categories.indexOfFirst { it.id == selectedCategoryId }
        val newIndex = categories.indexOfFirst { it.id == categoryId }
        selectedCategoryId = categoryId
        if (oldIndex >= 0) notifyItemChanged(oldIndex)
        if (newIndex >= 0) notifyItemChanged(newIndex)
    }

    fun setColors(@ColorInt active: Int, @ColorInt inactive: Int, @ColorInt activeBg: Int) {
        activeTint = active
        inactiveTint = inactive
        activeBgTint = activeBg
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryIconBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position])
    }

    override fun getItemCount(): Int = categories.size

    inner class CategoryViewHolder(
        private val binding: ItemCategoryIconBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(category: LauncherCategory) {
            val isSelected = category.id == selectedCategoryId
            binding.categoryIcon.setImageResource(CategoryIcons.drawableForKey(category.iconKey))
            binding.categoryIcon.imageTintList =
                ColorStateList.valueOf(if (isSelected) activeTint else inactiveTint)
            binding.categoryIcon.contentDescription = category.name
            binding.categoryButton.backgroundTintList =
                ColorStateList.valueOf(if (isSelected) activeBgTint else 0x00000000)

            binding.categoryButton.setOnClickListener {
                onCategoryClick(category)
            }
            binding.categoryButton.setOnLongClickListener {
                onCategoryLongClick?.invoke(category)
                onCategoryLongClick != null
            }
        }
    }
}
