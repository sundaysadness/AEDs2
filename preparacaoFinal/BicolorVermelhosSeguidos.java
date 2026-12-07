public class BicolorVermelhosSeguidos {
    boolean semVermelhos(No i)
    {
        boolean r = true;
        if(i != null)
        {
            if(i.cor)
            {
                if((i.esq != null && i.esq.cor) || 
                (i.dir != null && i.dir.cor))
                { r = false; }
                if(r)
                {
                    r = semVermelhos(i.esq) && semVermelhos(i.dir); 
                }
            }
        }
        return r;
    }

    boolean semVermelhos()
    {
        boolean r = false;
        if(raiz != null && !raiz.cor) r = semVermelhos(raiz);
        return r;
    }
}
