package com.example.broker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.broker.R

class StockDetailFragment : Fragment() {

    private val stockDescriptions = mapOf(
        "AAPL" to "Apple Inc. — американская корпорация, производитель персональных и планшетных компьютеров, аудиоплееров, программного обеспечения и других электронных устройств.\n\nКомпания уделяет большое внимание дизайну, удобству использования и интеграции между своими продуктами, что формирует лояльное сообщество пользователей. Её платформы, такие как App Store, iCloud и Apple Music, создают значительные потоки доходов, не зависящие от продажи аппаратуры.\n\nФинансовая устойчивость Apple подкреплена огромными денежными резервами, высокой рентабельностью и сильной позицией на рынке потребительской электроники. Компания активно инвестирует в разработки в области дополненной реальности (AR), искусственного интеллекта (AI) и автомобилестроения, что открывает перспективы для будущего роста.",
        "TSLA" to "Tesla, Inc. — американская компания, производитель электромобилей, электрических трансмиссий, солнечных батарей и другой энергетической продукции.\n\nБлагодаря своим достижениям в области аккумуляторных технологий, автопилота и производственных инноваций, Tesla значительно повлияла на традиционную автомобильную промышленность. Компания не только производит дорогие премиальные автомобили, но и стремится сделать электромобили доступными для массового потребителя.\n\nTesla также активно развивает бизнес в сфере солнечной энергетики и систем хранения энергии, таких как Powerwall и Megapack. С растущим спросом на электромобили и ужесточением экологических норм по всему миру, Tesla остаётся ключевым игроком в трансформации глобального транспорта и энергетической инфраструктуры.",
        "GOOGL" to "Alphabet Inc., материнская компания Google, доминирует в поисковой рекламе и облачных вычислениях. Google Search, YouTube и Google Ads остаются основными источниками дохода компании.\n\nПомимо этого, Alphabet инвестирует в различные проекты через свои подразделения, такие как Waymo (автономные транспортные средства), Verily (здравоохранение) и DeepMind (искусственный интеллект), что делает её центром технологических инноваций.\n\nGoogle Cloud Platform (GCP) активно конкурирует с Amazon Web Services (AWS) и Microsoft Azure, обеспечивая устойчивый рост в сегменте облачных услуг. Стратегия Alphabet — использовать свои огромные данные и мощные вычислительные ресурсы для развития ИИ, что открывает новые горизонты в поиске, рекламе, медицине и других областях.",
        "MSFT" to "Microsoft — один из лидеров в области корпоративного программного обеспечения, облачных вычислений и операционных систем. Её облачный сервис Azure стал критически важной частью инфраструктуры многих компаний, конкурируя с AWS.\n\nПомимо этого, Microsoft владеет такими популярными продуктами, как Windows, Office 365, LinkedIn и GitHub, что делает её универсальным поставщиком решений для бизнеса и разработчиков.\n\nКомпания также активно инвестирует в искусственный интеллект, включая интеграцию ChatGPT в свои продукты через партнёрство с OpenAI. Сильная финансовая позиция, дивидендная история и фокус на корпоративном секторе делают Microsoft привлекательной инвестицией на долгосрочной основе.",
        "AMZN" to "Amazon.com, Inc. — крупнейший в мире интернет-магазин и один из ведущих поставщиков облачных услуг через Amazon Web Services (AWS). AWS приносит значительную часть прибыли Amazon, обеспечивая высокую маржу и устойчивый рост.\n\nКомпания также активна в сфере стриминга (Prime Video), логистики и производства потребительской электроники (например, Echo и Alexa).\n\nНесмотря на высокую конкуренцию в розничной торговле и регулирование, Amazon продолжает расширяться в новых сегментах, включая здравоохранение, автономные транспортные средства и логистику с помощью дронов. Её обширная инфраструктура, клиентская лояльность и масштаб делают Amazon мощной силой на рынке."
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_stock_detail, container, false)

        val selectedStockSymbol = arguments?.getString("selected_symbol") ?: "UNKNOWN"

        val symbolTextView = view.findViewById<TextView>(R.id.stock_symbol)
        val descriptionTextView = view.findViewById<TextView>(R.id.stock_description)

        symbolTextView.text = selectedStockSymbol
        descriptionTextView.text = stockDescriptions[selectedStockSymbol.uppercase()] ?: "Описание недоступно."

        val buyButton = view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_buy)
        val sellButton = view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_sell)

        buyButton.setOnClickListener {
            showCustomToast("Куплено")
        }

        sellButton.setOnClickListener {
            showCustomToast("Продано")
        }

        return view
    }

    private fun showCustomToast(message: String) {
        val layout = LayoutInflater.from(context).inflate(R.layout.custom_toast_layout, null)

        val text = layout.findViewById<TextView>(R.id.toast_text)
        text.text = message

        val toast = Toast(context)
        toast.duration = Toast.LENGTH_SHORT
        toast.view = layout

        toast.show()
    }
}