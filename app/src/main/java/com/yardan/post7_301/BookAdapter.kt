import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.yardan.post7_301.Book
import com.yardan.post7_301.databinding.ItemBookBinding
import com.bumptech.glide.Glide
import com.yardan.post7_301.BookDetailActivity
import android.content.Intent


class BookAdapter(private var list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.CardTitle.text = book.title
            binding.CardDate.text = book.releaseDate

            Glide.with(binding.imgCover.context)
                .load(book.cover)
                .into(binding.imgCover)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
        val book = list[position]

        holder.itemView.setOnClickListener {
            val ctx = holder.itemView.context
            val intent = Intent(ctx, BookDetailActivity::class.java)

            intent.putExtra("title", book.title)
            intent.putExtra("originalTitle", book.originalTitle)
            intent.putExtra("date", book.releaseDate)
            intent.putExtra("description", book.description)
            intent.putExtra("cover", book.cover)

            ctx.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size



}
